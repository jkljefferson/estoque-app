package com.estoque.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Ponto de entrada da aplicacao.
 *
 * Projeto criado para praticar Padroes de Projeto (GoF) aplicados a um
 * cenario real: controle de estoque com entrada/saida de itens e preco.
 */
@SpringBootApplication
public class EstoqueApplication {

    public static void main(String[] args) {
        SpringApplication.run(EstoqueApplication.class, args);
    }
}
