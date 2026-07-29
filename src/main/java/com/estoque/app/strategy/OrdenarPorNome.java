package com.estoque.app.strategy;

import com.estoque.app.model.Item;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;

@Component
public class OrdenarPorNome implements OrdenacaoStrategy {

    @Override
    public List<Item> ordenar(List<Item> itens) {
        return itens.stream()
                .sorted(Comparator.comparing(Item::getNome, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    @Override
    public String getChave() {
        return "nome";
    }
}
