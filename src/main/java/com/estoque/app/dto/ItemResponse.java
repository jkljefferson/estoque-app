package com.estoque.app.dto;

import com.estoque.app.decorator.ItemComponent;
import com.estoque.app.model.Categoria;
import com.estoque.app.model.Item;

/**
 * DTO de saida. O preco exibido (precoFinal) ja vem calculado atraves do
 * padrao Decorator (ver ItemBase / PromocaoDecorator), entao o front-end
 * nao precisa saber nada sobre como o desconto e aplicado.
 */
public class ItemResponse {

    private final Long id;
    private final String nome;
    private final Categoria categoria;
    private final double precoOriginal;
    private final double precoFinal;
    private final String seloPromocional;
    private final int quantidade;
    private final String unidadeMedida;
    private final String fornecedor;
    private final boolean emPromocao;
    private final boolean estoqueBaixo;

    public ItemResponse(Item item, ItemComponent componenteDecorado) {
        this.id = item.getId();
        this.nome = item.getNome();
        this.categoria = item.getCategoria();
        this.precoOriginal = item.getPreco();
        this.precoFinal = componenteDecorado.getPrecoFinal();
        this.seloPromocional = componenteDecorado.getSeloPromocional();
        this.quantidade = item.getQuantidade();
        this.unidadeMedida = item.getUnidadeMedida();
        this.fornecedor = item.getFornecedor();
        this.emPromocao = item.isEmPromocao();
        this.estoqueBaixo = item.estoqueBaixo();
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public double getPrecoOriginal() {
        return precoOriginal;
    }

    public double getPrecoFinal() {
        return precoFinal;
    }

    public String getSeloPromocional() {
        return seloPromocional;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public String getUnidadeMedida() {
        return unidadeMedida;
    }

    public String getFornecedor() {
        return fornecedor;
    }

    public boolean isEmPromocao() {
        return emPromocao;
    }

    public boolean isEstoqueBaixo() {
        return estoqueBaixo;
    }
}
