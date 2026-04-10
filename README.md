# Eventos

Aplicacao full-stack para gestao de eventos, desenvolvida com Java + Spring Boot no backend, Angular no frontend, PostgreSQL no banco de dados e Docker para subir o ambiente completo.

## Tecnologias

- Java 17
- Spring Boot
- Spring Data JPA
- Flyway
- PostgreSQL
- Angular
- Bootstrap
- Docker e Docker Compose

## Funcionalidades

- Cadastro de eventos
- Listagem paginada
- Detalhamento de evento
- Edicao de evento
- Exclusao logica (soft delete)
- Validacoes no backend
- Documentacao da API com Swagger

## Como executar com Docker

1. Crie um arquivo `.env` com base no `.env.exemplo`
2. Execute:

```bash
docker compose up --build
```

## Acessos

- Frontend: [http://localhost:4200](http://localhost:4200)
- Backend: [http://localhost:8080](http://localhost:8080)
- Swagger: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

## Estrutura

- `src/`: backend Spring Boot
- `frontend/`: frontend Angular
- `postman/`: collection para testes da API

## Observacoes

- O banco utiliza migration com Flyway
- O backend possui testes unitarios e teste de integracao com H2
- O frontend consome a API REST do backend
