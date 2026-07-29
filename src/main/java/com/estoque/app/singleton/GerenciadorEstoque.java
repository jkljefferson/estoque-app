package com.estoque.app.singleton;

import com.estoque.app.model.Item;
import com.estoque.app.observer.EstoqueObserver;
import com.estoque.app.observer.EstoqueSubject;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

/**
 * PADRAO: Singleton (implementacao classica, sem depender do Spring)
 *
 * Problema que resolve: precisamos de UM unico ponto de verdade para os
 * dados do estoque em memoria, acessivel de qualquer lugar da aplicacao,
 * sem que multiplas instancias divirjam entre si.
 *
 * Optei por implementar o Singleton "na unha" (construtor privado +
 * instancia estatica), em vez de simplesmente usar um @Service do Spring
 * (que ja e singleton por escopo padrao), justamente para deixar visivel
 * e didatico o mecanismo classico do padrao GoF. O EstoqueService (camada
 * Spring) apenas delega para esta classe.
 */
public final class GerenciadorEstoque implements EstoqueSubject {

    private static volatile GerenciadorEstoque instancia;

    private final Map<Long, Item> itens = new LinkedHashMap<>();
    private final AtomicLong sequenciaId = new AtomicLong(1);
    private final CopyOnWriteArrayList<EstoqueObserver> observers = new CopyOnWriteArrayList<>();

    private GerenciadorEstoque() {
    }

    public static GerenciadorEstoque getInstance() {
        if (instancia == null) {
            synchronized (GerenciadorEstoque.class) {
                if (instancia == null) {
                    instancia = new GerenciadorEstoque();
                }
            }
        }
        return instancia;
    }

    public Item salvar(Item item) {
        if (item.getId() == null) {
            item.setId(sequenciaId.getAndIncrement());
        }
        item.tocarAtualizacao();
        itens.put(item.getId(), item);
        notificarObservers(item);
        return item;
    }

    public boolean remover(Long id) {
        Item removido = itens.remove(id);
        return removido != null;
    }

    public Optional<Item> buscarPorId(Long id) {
        return Optional.ofNullable(itens.get(id));
    }

    public Collection<Item> listarTodos() {
        return itens.values();
    }

    @Override
    public void adicionarObserver(EstoqueObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removerObserver(EstoqueObserver observer) {
        observers.remove(observer);
    }

    private void notificarObservers(Item item) {
        for (EstoqueObserver observer : observers) {
            observer.aoEstoqueMudar(item);
        }
    }
}
