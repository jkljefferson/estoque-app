# 📦 Controle de Estoque — Padrões de Projeto em Java

Aplicação web para controle de estoque (cadastro, entrada, saída e precificação
de itens), desenvolvida para consolidar o estudo de **Padrões de Projeto
(Design Patterns)** aplicados a um cenário real, usando **Java 17 + Spring
Boot**.

O objetivo não foi só "fazer funcionar", mas usar cada padrão onde ele
realmente resolve um problema de design — e explicar o porquê.

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3-green)
![License](https://img.shields.io/badge/license-MIT-blue)

## ✨ Funcionalidades

- Cadastrar novos itens (nome, categoria, preço, quantidade, fornecedor)
- Dar entrada e saída de unidades em estoque
- Remover itens
- Ordenar o estoque por nome, preço ou quantidade
- Aplicar promoção (desconto) a um item, sem alterar seu preço "de tabela"
- Alertas automáticos quando um item entra em estoque baixo
- Interface web própria (sem frameworks JS), com identidade visual de
  "etiqueta de prateleira de armazém"

## 🧩 Padrões de Projeto aplicados

| Padrão | Onde está | Problema que resolve |
|---|---|---|
| **Builder** | `builder/ItemBuilder.java` | Montar um `Item` com campos obrigatórios e opcionais de forma fluente e legível, sem um construtor gigante |
| **Factory Method** | `factory/ItemFactory.java` | Criar itens já com valores padrão sensatos por categoria (ex: alimento → kg, bebida → L), sem espalhar essa regra pelo código |
| **Strategy** | `strategy/*.java` | Trocar o critério de ordenação do estoque (nome, preço, quantidade) em tempo de execução, sem `if/else` acoplado |
| **Observer** | `observer/*.java` | Avisar automaticamente quando um item entra em estado de estoque baixo, sem acoplar essa lógica ao gerenciador de estoque |
| **Singleton** | `singleton/GerenciadorEstoque.java` | Garantir um único ponto de verdade para os dados do estoque em memória, implementado de forma clássica (construtor privado + instância estática) |
| **Decorator** | `decorator/*.java` | Aplicar desconto promocional a um item "por fora", sem criar uma subclasse `ItemPromocional` nem sujar a classe `Item` |

Cada classe de padrão tem um comentário Javadoc explicando **o problema que
motivou o uso daquele padrão especificamente ali** — a ideia é que o código
sirva de material de estudo, não só de exemplo solto.

## 🏗️ Arquitetura

```
model/       → Item, Categoria (entidades de domínio)
builder/     → Builder
factory/     → Factory Method
strategy/    → Strategy (ordenação)
observer/    → Observer (alertas de estoque baixo)
decorator/   → Decorator (promoção)
singleton/   → Singleton (repositório em memória)
service/     → orquestra todos os padrões acima
controller/  → API REST + página web
dto/         → objetos de entrada/saída da API
```

Os dados ficam em memória (sem banco de dados), o que mantém o projeto fácil
de rodar e focado no que importa aqui: os padrões de projeto. Trocar por
persistência real (JPA/H2) seria uma evolução natural — a camada de serviço
já isola essa decisão.

## 🚀 Como rodar

Pré-requisitos: **Java 17+** e **Maven** (ou use o wrapper, se você gerar um
com `mvn -N io.takari:maven:wrapper`).

```bash
git clone <url-do-seu-repositorio>
cd estoque-app
mvn spring-boot:run
```

Depois acesse: **http://localhost:8080**

Para rodar os testes:

```bash
mvn test
```

## 🔌 Endpoints da API

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/api/itens?ordenarPor=nome\|preco\|quantidade` | Lista os itens |
| `POST` | `/api/itens` | Cadastra um novo item |
| `PATCH` | `/api/itens/{id}/quantidade` | Ajusta a quantidade (`{"delta": 1}` ou `{"delta": -1}`) |
| `PATCH` | `/api/itens/{id}/promocao` | Liga/desliga a promoção do item |
| `DELETE` | `/api/itens/{id}` | Remove um item |
| `GET` | `/api/itens/alertas` | Lista os alertas de estoque baixo ativos |
| `GET` | `/api/itens/categorias` | Lista as categorias disponíveis |

## 🛠️ Tecnologias

- Java 17
- Spring Boot 3 (Web, Thymeleaf, Validation)
- HTML, CSS e JavaScript puro no front-end
- JUnit 5 para os testes

## 📚 Contexto

Projeto criado como entrega final de um estudo sobre Padrões de Projeto
(Design Patterns), explorando os conceitos na prática em vez de apenas
reproduzir exemplos teóricos.

## 📄 Licença

Distribuído sob a licença MIT. Sinta-se livre para usar como referência de
estudo.
