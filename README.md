# Raízes do Nordeste API

API desenvolvida para o projeto prático da trilha Back-end, simulando uma solução para a rede de lanchonetes Raízes do Nordeste.

## Tecnologias utilizadas

* Java 21
* Spring Boot
* Spring Data JPA
* Spring Security
* PostgreSQL
* Swagger/OpenAPI
* Postman

## Como executar o projeto

1. Criar o banco PostgreSQL:

```sql
CREATE DATABASE raizesdb;
```

2. Configurar o arquivo `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/raizesdb
spring.datasource.username=postgres
spring.datasource.password=123456
```

3. Executar a aplicação pela classe:

```text
RaizesBackendApplication
```

4. Acessar o Swagger:

```text
http://localhost:8080/swagger-ui/index.html
```

## Endpoints principais

* `POST /auth/registrar`
* `POST /auth/login`
* `POST /produtos`
* `GET /produtos`
* `POST /pedidos`
* `GET /pedidos`
* `GET /pedidos?canalPedido=APP`
* `POST /pagamentos/mock`

## Fluxo principal implementado

O fluxo principal implementado foi:

```text
Criação de pedido → pagamento mock → atualização do status do pedido
```

O sistema permite criar pedidos informando o canal de origem, como APP, TOTEM, BALCAO, PICKUP ou WEB. Em seguida, o pagamento é simulado por meio de um endpoint mock, retornando aprovação ou recusa. Conforme o resultado, o status do pedido é atualizado.

## Testes

Os testes foram organizados em uma coleção Postman exportada no arquivo:

```text
raizes-postman.json
```

## Observações

Este projeto implementa um MVP da solução proposta, priorizando o fluxo principal de pedidos e pagamento mock, além de cadastro/login, consulta de produtos, filtro por canal de pedido e documentação via Swagger.
