package com.estoque.app.decorator;

/**
 * PADRAO: Decorator
 *
 * Problema que resolve: um item pode entrar em "promocao" (ganhar um
 * desconto e um selo visual) sem que isso vire um novo campo espalhado
 * pela classe Item ou uma nova subclasse "ItemPromocional". O Decorator
 * "embrulha" o item original e adiciona esse comportamento por fora,
 * de forma composicional.
 */
public interface ItemComponent {

    String getNomeExibicao();

    double getPrecoFinal();

    /** Texto explicando o motivo do preco (ex: "15% OFF"), ou null se nao houver. */
    String getSeloPromocional();
}
