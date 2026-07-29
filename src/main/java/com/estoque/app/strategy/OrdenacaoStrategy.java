package com.estoque.app.strategy;

import com.estoque.app.model.Item;

import java.util.List;

/**
 * PADRAO: Strategy
 *
 * Problema que resolve: o usuario pode querer ver o estoque ordenado de
 * formas diferentes (por nome, por preco, por quantidade). Em vez de um
 * metodo unico cheio de "if/else" para cada criterio, cada criterio vira
 * uma estrategia intercambiavel, escolhida em tempo de execucao.
 */
public interface OrdenacaoStrategy {

    List<Item> ordenar(List<Item> itens);

    String getChave();
}
