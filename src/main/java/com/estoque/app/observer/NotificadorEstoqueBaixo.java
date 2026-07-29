package com.estoque.app.observer;

import com.estoque.app.model.Item;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * PADRAO: Observer (implementacao concreta).
 *
 * Sempre que um item entra em estado de estoque baixo, este observer
 * registra um alerta. O front-end consome esses alertas via
 * GET /api/itens/alertas para mostrar um aviso na tela.
 *
 * Usa um Map por item (chave = id do item) para nao acumular alertas
 * duplicados do mesmo item.
 */
@Component
public class NotificadorEstoqueBaixo implements EstoqueObserver {

    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final Map<Long, String> alertasAtivos = new LinkedHashMap<>();

    @Override
    public void aoEstoqueMudar(Item item) {
        if (item.estoqueBaixo()) {
            String mensagem = String.format(
                    "Estoque baixo: \"%s\" tem apenas %d %s restante(s) (%s)",
                    item.getNome(), item.getQuantidade(), item.getUnidadeMedida(),
                    LocalDateTime.now().format(FORMATO_HORA)
            );
            alertasAtivos.put(item.getId(), mensagem);
        } else {
            alertasAtivos.remove(item.getId());
        }
    }

    public void limparAlerta(Long itemId) {
        alertasAtivos.remove(itemId);
    }

    public List<String> getAlertas() {
        return Collections.unmodifiableList(List.copyOf(alertasAtivos.values()));
    }
}
