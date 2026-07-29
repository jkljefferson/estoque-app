package com.estoque.app.dto;

import com.estoque.app.model.Categoria;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO recebido do front-end ao criar um novo item.
 * Mantido separado da entidade Item para nao expor a classe de dominio
 * diretamente na API (boa pratica, independente de Design Patterns).
 */
public class ItemRequest {

    @NotBlank(message = "O nome e obrigatorio")
    private String nome;

    @NotNull(message = "A categoria e obrigatoria")
    private Categoria categoria;

    @NotNull(message = "O preco e obrigatorio")
    @DecimalMin(value = "0.0", message = "O preco nao pode ser negativo")
    private Double preco;

    @NotNull(message = "A quantidade e obrigatoria")
    @Min(value = 0, message = "A quantidade nao pode ser negativa")
    private Integer quantidade;

    private String fornecedor;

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

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public String getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(String fornecedor) {
        this.fornecedor = fornecedor;
    }
}
