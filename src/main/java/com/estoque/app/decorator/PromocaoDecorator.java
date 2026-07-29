package com.estoque.app.decorator;

/**
 * PADRAO: Decorator (decorador concreto)
 *
 * Embrulha qualquer ItemComponent e aplica um percentual de desconto
 * sobre o preco final, alem de expor um selo textual para a UI.
 * Como implementa a mesma interface que decora, decoradores poderiam
 * ate ser empilhados (ex: Promocao + FreteGratis) sem alterar Item.
 */
public class PromocaoDecorator implements ItemComponent {

    private static final double PERCENTUAL_DESCONTO = 0.15; // 15%

    private final ItemComponent itemDecorado;

    public PromocaoDecorator(ItemComponent itemDecorado) {
        this.itemDecorado = itemDecorado;
    }

    @Override
    public String getNomeExibicao() {
        return itemDecorado.getNomeExibicao();
    }

    @Override
    public double getPrecoFinal() {
        double precoOriginal = itemDecorado.getPrecoFinal();
        return Math.round(precoOriginal * (1 - PERCENTUAL_DESCONTO) * 100.0) / 100.0;
    }

    @Override
    public String getSeloPromocional() {
        return String.format("%.0f%% OFF", PERCENTUAL_DESCONTO * 100);
    }
}
