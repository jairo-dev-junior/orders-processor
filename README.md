# orders-processor

Projeto Java com Spring Boot e Kafka para estudo de processamento de pedidos.

## Objetivo

Este projeto simula um fluxo simples de pedidos:

1. A API recebe uma requisição HTTP para criar um pedido.
2. O pedido gera um evento `order-created`.
3. O Kafka entrega esse evento para um consumidor interno.
4. O consumidor registra o processamento do pedido.

## Stack

- Java 24
- Spring Boot 4.0.3
- Spring for Apache Kafka
- Maven
- Docker Compose para subir Kafka localmente

## Estrutura

- `src/main/java/.../api`: endpoints HTTP
- `src/main/java/.../application`: regras de aplicação
- `src/main/java/.../config`: configuração de tópicos
- `src/main/java/.../domain`: modelos do domínio
- `src/main/java/.../messaging`: consumidores Kafka

## Como subir o Kafka localmente

```bash
docker compose up -d
```

## Como rodar a aplicação

Requer JDK 24 e Maven compatível:

```bash
mvn spring-boot:run
```

## Endpoint inicial

```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "orderId": "ORD-1001",
    "customerId": "CUST-01",
    "totalAmount": 249.90
  }'
```
