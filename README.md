# DR3-TP1

Serviços desenvolvidos durante o DR3-TP1, dois simples serviços desenvolvidos utilizando Spring Boot Cloud, comunicando entre si.

O serviço de pedidos comunica com o serviço de usuários em algumas operações, por exemplo, criar pedido, listar pedidos de um usuário específico.

## Arquitetura

```
Orders API (8080) -----> Users API (8081)
     |                        |
   H2 DB                    H2 DB
```

## Executar

```bash
# Users API (porta 8081)
cd DR3-TP1-users-API && ./mvnw spring-boot:run

# Orders API (porta 8080) - em outro terminal
cd DR3-TP1-orders-API && ./mvnw spring-boot:run
```

## Serviços

- **Users**: `http://localhost:8081/api/users`
- **Orders**: `http://localhost:8080/api/orders`

## Rotas

### Users API

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | /api/users | Lista todos |
| GET | /api/users/{id} | Busca por ID |
| POST | /api/users | Cria usuário |
| PUT | /api/users/{id} | Atualiza |
| DELETE | /api/users/{id} | Remove |

### Orders API

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | /api/orders | Lista todos |
| GET | /api/orders/{id} | Busca por ID |
| GET | /api/orders/user/{userId} | Pedidos de um usuário |
| POST | /api/orders | Cria pedido |
| PATCH | /api/orders/{id}/status | Atualiza status |
| DELETE | /api/orders/{id} | Remove |

## Dados de Teste

Ambos os serviços possuem um `DataLoader` que popula o banco com dados iniciais ao subir a aplicação.

## Tecnologias Utilizadas no Projeto

- **Spring Boot** - framework base das duas APIs
- **Spring Data JPA** - persistência dos dados (usuários e pedidos)
- **H2** - banco em memória para desenvolvimento
- **OpenFeign** - comunicação entre os serviços (Orders busca dados de Users)
- **Lombok** - reduzir boilerplate nas classes