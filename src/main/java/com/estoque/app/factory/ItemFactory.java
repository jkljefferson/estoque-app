package com.estoque.app.factory;

import com.estoque.app.builder.ItemBuilder;
import com.estoque.app.model.Categoria;
import com.estoque.app.model.Item;

/**
 * PADRAO: Factory Method
 *
 * Problema que resolve: a criacao de um Item envolve uma regra de negocio
 * (qual unidade de medida usar por padrao, dependendo da categoria) que
 * nao deveria ficar espalhada pelo Controller ou pelo Service.
 *
 * A ItemFactory centraliza "como criar um item" para cada categoria,
 * delegando a montagem propriamente dita para o ItemBuilder (padrao Builder).
 * Assim, Builder e Factory Method trabalham juntos: o Builder cuida do
 * "como montar passo a passo", a Factory cuida do "com quais valores
 * padrao, dependendo do tipo".
 */
public class ItemFactory {

    private ItemFactory() {
        // classe utilitaria, nao deve ser instanciada
    }

    public static Item criarItem(String nome, Categoria categoria, double preco,
                                  int quantidade, String fornecedor) {
        return ItemBuilder.novo()
                .nome(nome)
                .categoria(categoria)
                .preco(preco)
                .quantidade(quantidade)
                .fornecedor(fornecedor)
                .build();
    }

    /**
     * Fabrica de conveniencia para reposicao rapida de um item ja existente
     * (usada, por exemplo, ao duplicar um item para uma nova remessa).
     */
    public static Item criarReposicao(Item original, int quantidadeAdicional) {
        return ItemBuilder.novo()
                .nome(original.getNome())
                .categoria(original.getCategoria())
                .preco(original.getPreco())
                .quantidade(original.getQuantidade() + quantidadeAdicional)
                .unidadeMedida(original.getUnidadeMedida())
                .fornecedor(original.getFornecedor())
                .build();
    }
}
