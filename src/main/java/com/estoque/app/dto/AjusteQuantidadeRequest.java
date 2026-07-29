package com.estoque.app.dto;

/**
 * DTO usado para entrada/saida de estoque.
 * "delta" positivo = entrada de itens; negativo = saida/retirada.
 */
public class AjusteQuantidadeRequest {

    private int delta;

    public int getDelta() {
        return delta;
    }

    public void setDelta(int delta) {
        this.delta = delta;
    }
}
