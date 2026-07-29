package com.estoque.app.observer;

/**
 * PADRAO: Observer (papel de "Subject"/observavel).
 * Quem implementa esta interface e capaz de manter uma lista de
 * observadores e avisa-los quando o estoque de algum item muda.
 */
public interface EstoqueSubject {

    void adicionarObserver(EstoqueObserver observer);

    void removerObserver(EstoqueObserver observer);
}
