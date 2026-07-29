package com.estoque.app.builder;

import com.estoque.app.model.Categoria;
import com.estoque.app.model.Item;

/**
 * PADRAO: Builder
 *
 * Problema que resolve: Item tem varios campos, alguns obrigatorios
 * (nome, categoria, preco, quantidade) e outros opcionais (fornecedor,
 * unidade de medida, promocao). Um construtor unico com todos esses
 * parametros seria dificil de ler e de usar corretamente.
 *
 * O Builder permite montar o objeto passo a passo, de forma fluente e
 * legivel, so exigindo os campos realmente obrigatorios no final.
 */
public class ItemBuilder {

    private final Item item = new Item();
    private boolean nomeDefinido = false;
    private boolean categoriaDefinida = false;

    public static ItemBuilder novo() {
        return new ItemBuilder();
    }

    public ItemBuilder nome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do item nao pode ser vazio.");
        }
        item.setNome(nome.trim());
        this.nomeDefinido = true;
        return this;
    }

    public ItemBuilder categoria(Categoria categoria) {
        item.setCategoria(categoria);
        // Preenche a unidade de medida com o padrao da categoria;
        // pode ser sobrescrita depois com unidadeMedida(...)
        item.setUnidadeMedida(categoria.getUnidadeMedidaPadrao());
        this.categoriaDefinida = true;
        return this;
    }

    public ItemBuilder preco(double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("O preco nao pode ser negativo.");
        }
        item.setPreco(preco);
        return this;
    }

    public ItemBuilder quantidade(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("A quantidade nao pode ser negativa.");
        }
        item.setQuantidade(quantidade);
        return this;
    }

    public ItemBuilder unidadeMedida(String unidadeMedida) {
        if (unidadeMedida != null && !unidadeMedida.isBlank()) {
            item.setUnidadeMedida(unidadeMedida);
        }
        return this;
    }

    public ItemBuilder fornecedor(String fornecedor) {
        item.setFornecedor(fornecedor);
        return this;
    }

    public ItemBuilder emPromocao(boolean emPromocao) {
        item.setEmPromocao(emPromocao);
        return this;
    }

    public Item build() {
        if (!nomeDefinido) {
            throw new IllegalStateException("Nao e possivel criar um item sem nome.");
        }
        if (!categoriaDefinida) {
            throw new IllegalStateException("Nao e possivel criar um item sem categoria.");
        }
        return item;
    }
}
