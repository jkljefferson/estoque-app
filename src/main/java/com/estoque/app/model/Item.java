package com.estoque.app.model;

import java.time.LocalDateTime;

/**
 * Representa um item guardado no estoque.
 *
 * Esta classe e intencionalmente "burra" (sem logica de negocio complexa):
 * quem monta um Item de forma flexivel e o {@link com.estoque.app.builder.ItemBuilder}
 * (padrao Builder), e quem decide os valores padrao por categoria e o
 * {@link com.estoque.app.factory.ItemFactory} (padrao Factory Method).
 */
public class Item {

    public static final int LIMITE_ESTOQUE_BAIXO = 5;

    private Long id;
    private String nome;
    private Categoria categoria;
    private double preco;
    private int quantidade;
    private String unidadeMedida;
    private String fornecedor;
    private boolean emPromocao;
    private LocalDateTime criadoEm;
    private LocalDateTime atualizadoEm;

    public Item() {
        this.criadoEm = LocalDateTime.now();
        this.atualizadoEm = LocalDateTime.now();
    }

    public boolean estoqueBaixo() {
        return this.quantidade <= LIMITE_ESTOQUE_BAIXO;
    }

    public void tocarAtualizacao() {
        this.atualizadoEm = LocalDateTime.now();
    }

    // ---- Getters e Setters ----

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public String getUnidadeMedida() {
        return unidadeMedida;
    }

    public void setUnidadeMedida(String unidadeMedida) {
        this.unidadeMedida = unidadeMedida;
    }

    public String getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(String fornecedor) {
        this.fornecedor = fornecedor;
    }

    public boolean isEmPromocao() {
        return emPromocao;
    }

    public void setEmPromocao(boolean emPromocao) {
        this.emPromocao = emPromocao;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public LocalDateTime getAtualizadoEm() {
        return atualizadoEm;
    }
}
