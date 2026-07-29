package com.estoque.app;

import com.estoque.app.builder.ItemBuilder;
import com.estoque.app.decorator.ItemBase;
import com.estoque.app.decorator.ItemComponent;
import com.estoque.app.decorator.PromocaoDecorator;
import com.estoque.app.factory.ItemFactory;
import com.estoque.app.model.Categoria;
import com.estoque.app.model.Item;
import com.estoque.app.observer.NotificadorEstoqueBaixo;
import com.estoque.app.singleton.GerenciadorEstoque;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes simples focados em demonstrar o comportamento de cada padrao,
 * nao em cobertura exaustiva.
 */
class PadroesProjetoTest {

    @Test
    void builderDeveExigirCamposObrigatorios() {
        assertThrows(IllegalStateException.class, () -> ItemBuilder.novo().nome("Caneta").build());
    }

    @Test
    void builderDeveMontarItemComValoresPreenchidos() {
        Item item = ItemBuilder.novo()
                .nome("Caneta azul")
                .categoria(Categoria.OUTRO)
                .preco(2.5)
                .quantidade(10)
                .build();

        assertEquals("Caneta azul", item.getNome());
        assertEquals(2.5, item.getPreco());
        assertEquals("un", item.getUnidadeMedida());
    }

    @Test
    void factoryDeveAplicarUnidadeDeMedidaPadraoPorCategoria() {
        Item arroz = ItemFactory.criarItem("Arroz 5kg", Categoria.ALIMENTO, 24.9, 20, "Distribuidora X");
        assertEquals("kg", arroz.getUnidadeMedida());

        Item refrigerante = ItemFactory.criarItem("Refrigerante 2L", Categoria.BEBIDA, 8.5, 15, null);
        assertEquals("L", refrigerante.getUnidadeMedida());
    }

    @Test
    void decoratorDeveAplicarDescontoDe15PorCento() {
        Item item = ItemFactory.criarItem("Fone Bluetooth", Categoria.ELETRONICO, 100.0, 5, null);

        ItemComponent semPromocao = new ItemBase(item);
        ItemComponent comPromocao = new PromocaoDecorator(semPromocao);

        assertEquals(100.0, semPromocao.getPrecoFinal());
        assertEquals(85.0, comPromocao.getPrecoFinal());
        assertEquals("15% OFF", comPromocao.getSeloPromocional());
    }

    @Test
    void observerDeveGerarAlertaQuandoEstoqueFicaBaixo() {
        GerenciadorEstoque gerenciador = GerenciadorEstoque.getInstance();
        NotificadorEstoqueBaixo notificador = new NotificadorEstoqueBaixo();
        gerenciador.adicionarObserver(notificador);

        Item item = ItemFactory.criarItem("Item de teste - estoque baixo", Categoria.OUTRO, 10.0, 3, null);
        gerenciador.salvar(item);

        assertTrue(item.estoqueBaixo());
        assertFalse(notificador.getAlertas().isEmpty());

        gerenciador.removerObserver(notificador);
    }
}
