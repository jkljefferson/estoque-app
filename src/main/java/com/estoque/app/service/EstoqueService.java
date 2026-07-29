package com.estoque.app.service;

import com.estoque.app.decorator.ItemBase;
import com.estoque.app.decorator.ItemComponent;
import com.estoque.app.decorator.PromocaoDecorator;
import com.estoque.app.dto.AjusteQuantidadeRequest;
import com.estoque.app.dto.ItemRequest;
import com.estoque.app.dto.ItemResponse;
import com.estoque.app.factory.ItemFactory;
import com.estoque.app.model.Item;
import com.estoque.app.observer.NotificadorEstoqueBaixo;
import com.estoque.app.singleton.GerenciadorEstoque;
import com.estoque.app.strategy.OrdenacaoStrategy;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/**
 * Camada de servico (Spring @Service) que orquestra os padroes de
 * projeto. E aqui que Builder+Factory, Strategy, Observer, Singleton e
 * Decorator se encontram, mas cada um continua isolado na sua propria
 * responsabilidade.
 */
@Service
public class EstoqueService {

    // Singleton classico (nao gerenciado pelo Spring de proposito, ver classe)
    private final GerenciadorEstoque gerenciador = GerenciadorEstoque.getInstance();

    private final NotificadorEstoqueBaixo notificador;
    private final Map<String, OrdenacaoStrategy> estrategiasPorChave = new HashMap<>();

    public EstoqueService(NotificadorEstoqueBaixo notificador, List<OrdenacaoStrategy> estrategias) {
        this.notificador = notificador;
        for (OrdenacaoStrategy estrategia : estrategias) {
            estrategiasPorChave.put(estrategia.getChave(), estrategia);
        }
    }

    @PostConstruct
    void registrarObservers() {
        gerenciador.adicionarObserver(notificador);
    }

    public ItemResponse criar(ItemRequest request) {
        Item item = ItemFactory.criarItem(
                request.getNome(),
                request.getCategoria(),
                request.getPreco(),
                request.getQuantidade(),
                request.getFornecedor()
        );
        gerenciador.salvar(item);
        return paraResponse(item);
    }

    public List<ItemResponse> listar(String ordenarPor) {
        List<Item> itens = List.copyOf(gerenciador.listarTodos());

        OrdenacaoStrategy estrategia = estrategiasPorChave.get(ordenarPor);
        List<Item> itensOrdenados = (estrategia != null) ? estrategia.ordenar(itens) : itens;

        return itensOrdenados.stream().map(this::paraResponse).toList();
    }

    public ItemResponse ajustarQuantidade(Long id, AjusteQuantidadeRequest request) {
        Item item = buscarOuFalhar(id);
        int novaQuantidade = item.getQuantidade() + request.getDelta();
        if (novaQuantidade < 0) {
            throw new IllegalArgumentException("Nao ha itens suficientes em estoque para essa retirada.");
        }
        item.setQuantidade(novaQuantidade);
        gerenciador.salvar(item); // salvar() dispara a notificacao aos observers
        return paraResponse(item);
    }

    public ItemResponse alternarPromocao(Long id) {
        Item item = buscarOuFalhar(id);
        item.setEmPromocao(!item.isEmPromocao());
        gerenciador.salvar(item);
        return paraResponse(item);
    }

    public void remover(Long id) {
        boolean removido = gerenciador.remover(id);
        if (!removido) {
            throw new NoSuchElementException("Item nao encontrado: " + id);
        }
        notificador.limparAlerta(id);
    }

    public List<String> listarAlertas() {
        return notificador.getAlertas();
    }

    private Item buscarOuFalhar(Long id) {
        return gerenciador.buscarPorId(id)
                .orElseThrow(() -> new NoSuchElementException("Item nao encontrado: " + id));
    }

    private ItemResponse paraResponse(Item item) {
        ItemComponent componente = new ItemBase(item);
        if (item.isEmPromocao()) {
            componente = new PromocaoDecorator(componente);
        }
        return new ItemResponse(item, componente);
    }
}
