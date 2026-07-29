package com.estoque.app.observer;

import com.estoque.app.model.Item;

/**
 * PADRAO: Observer
 *
 * Problema que resolve: quando o estoque de um item fica baixo, algo
 * precisa "reagir" a isso (gerar um alerta, notificar, logar). Em vez do
 * gerenciador de estoque saber diretamente o que fazer com esse evento,
 * ele apenas avisa a quem estiver "inscrito" (observando).
 *
 * Isso permite, por exemplo, adicionar no futuro um observer que envia
 * e-mail ou grava em log, sem tocar no codigo do gerenciador de estoque.
 */
public interface EstoqueObserver {

    void aoEstoqueMudar(Item item);
}
