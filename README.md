# TakeARisk API

API REST de análise de crédito feita em Java com Spring Boot. Cadastra clientes e calcula um score de crédito (0 a 1000) com base em renda, dívidas, idade e tipo de emprego, decidindo automaticamente entre aprovação e reprovação.

Projeto de estudo prático, construído do zero para aprender Spring Boot na prática — modelagem de banco, relacionamento entre entidades, regras de negócio e documentação de API.

## Tecnologias

- Java 17
- Spring Boot / Spring Data JPA
- MySQL
- Lombok
- Jackson
- Java HttpClient
- Swagger / OpenAPI
- Maven

## Funcionalidades

- Cadastro e consulta de clientes
- Cálculo de score de crédito (0 a 1000) por critérios: renda, dívidas, idade e emprego
- Histórico de análises vinculado ao cliente
- Decisão automática de aprovação/reprovação
- Documentação interativa via Swagger

## Como rodar

1. Clone o repositório:
\`\`\`bash
git clone https://github.com/soraiasiquelli/takearisk-api.git
\`\`\`

2. Crie o banco no MySQL:
\`\`\`sql
CREATE DATABASE take_a_risk;
\`\`\`

3. Configure \`src/main/resources/application.properties\`:
\`\`\`properties
spring.datasource.url=jdbc:mysql://localhost:3306/take_a_risk
spring.datasource.username=root
spring.datasource.password=sua_senha_aqui
spring.jpa.hibernate.ddl-auto=update
\`\`\`

4. Rode:
\`\`\`bash
mvn spring-boot:run
\`\`\`

5. Acesse o Swagger:
\`\`\`
http://localhost:8080/swagger-ui.html
\`\`\`

## Endpoints

| Método | Rota                     | Descrição                                 |
|--------|--------------------------|--------------------------------------------|
| POST   | \`/clientes\`               | Cadastra um cliente                        |
| GET    | \`/clientes/{id}\`          | Busca cliente por ID                       |
| POST   | \`/analise_credito/{id}\`   | Realiza a análise de crédito do cliente    |


---

Desenvolvido por [Soraia Siquelli](https://github.com/soraiasiquelli)
