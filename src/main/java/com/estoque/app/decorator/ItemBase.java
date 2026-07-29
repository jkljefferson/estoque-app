package com.estoque.app.decorator;

import com.estoque.app.model.Item;

/**
 * PADRAO: Decorator (componente concreto / base)
 * Representa o item "puro", sem nenhum decorador aplicado.
 */
public class ItemBase implements ItemComponent {

    private final Item item;

    public ItemBase(Item item) {
        this.item = item;
    }

    @Override
    public String getNomeExibicao() {
        return item.getNome();
    }

    @Override
    public double getPrecoFinal() {
        return item.getPreco();
    }

    @Override
    public String getSeloPromocional() {
        return null;
    }
}
