# CustomerConnect

API REST desenvolvida em Java com Spring Boot, voltada para o gerenciamento de clientes. O projeto tem como objetivo aplicar conceitos de desenvolvimento backend, persistência de dados e integração com banco de dados.

## Tecnologias utilizadas

![Tecnologias](https://skillicons.dev/icons?i=java,spring,mysql,docker,maven,git)

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Docker
- Maven

## Funcionalidades

- Cadastro de clientes;
- Consulta de clientes;
- Atualização e exclusão de registros;
- Paginação de resultados;
- Validação de dados, como CPF e e-mail;
- Persistência de dados utilizando MySQL.

## Arquitetura

O projeto utiliza uma arquitetura em camadas, separando as responsabilidades da aplicação:

- **Controller:** gerenciamento das requisições HTTP.
- **Service:** implementação das regras de negócio.
- **Repository:** comunicação com o banco de dados.
- **Entity:** representação das entidades.
- **DTO:** transferência de dados entre as camadas.

## Como executar

Clone o repositório:

```bash
git clone https://github.com/Canhadaz/CustomerConnect.git
cd CustomerConnect
```

Inicie o banco de dados utilizando Docker:

```bash
cd docker
docker compose up -d
cd ..
```

Configure as credenciais do banco de dados no `application.properties` ou nas variáveis de ambiente.

Execute a aplicação:

```bash
./mvnw spring-boot:run
```

A API estará disponível em:

```
http://localhost:8080
```

## Objetivo do projeto

Projeto desenvolvido para fins de estudo e aprimoramento dos conhecimentos em Java, Spring Boot, APIs REST e bancos de dados relacionais.