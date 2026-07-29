package com.estoque.app.model;

/**
 * Categorias possiveis para um item de estoque.
 * Cada categoria carrega sua unidade de medida padrao, usada pela
 * {@link com.estoque.app.factory.ItemFactory} (padrao Factory Method)
 * para preencher valores sensatos automaticamente na criacao do item.
 */
public enum Categoria {

    ALIMENTO("kg"),
    BEBIDA("L"),
    ELETRONICO("un"),
    LIMPEZA("un"),
    VESTUARIO("un"),
    OUTRO("un");

    private final String unidadeMedidaPadrao;

    Categoria(String unidadeMedidaPadrao) {
        this.unidadeMedidaPadrao = unidadeMedidaPadrao;
    }

    public String getUnidadeMedidaPadrao() {
        return unidadeMedidaPadrao;
    }
}
