# adotech-pi-api-springboot

---
# 🐾 AdoTech - API REST de Adoção e Resgate de Animais

> **Projeto Integrador** — API REST desenvolvida em Java com Spring Boot para gestão de pets, solicitações de adoção e resgate de animais de rua.

---

## 📌 Sumário
- [Sobre o Projeto](#-sobre-o-projeto)
- [Funcionalidades Principais](#-funcionalidades-principais)
- [Tecnologias Utilizadas](#-tecnologias-utilizadas)
- [Arquitetura e Segurança (RBAC & JWT)](#-arquitetura-e-segurança-rbac--jwt)
- [Contrato de Endpoints da API](#-contrato-de-endpoints-da-api)
- [Pré-requisitos e Configuração do Banco de Dados](#-pré-requisitos-e-configuração-do-banco-de-dados)
- [Como Executar a Aplicação](#-como-executar-a-aplicação)
- [Documentação Interativa (Swagger UI)](#-documentação-interativa-swagger-ui)
- [Equipe de Desenvolvimento](#-equipe-de-desenvolvimento)

---

## 📌 Sobre o Projeto

O **AdoTech** é uma plataforma desenvolvida para conectar ONGs, protetores independentes, voluntários e adotantes. A API REST fornece o backend para gerenciamento do catálogo de animais disponíveis, controle de solicitações de adoção e recebimento de pedidos de resgate de animais de rua.

A aplicação foi desenvolvida seguindo os princípios **Stateless** do modelo arquitetural REST, com respostas padronizadas em formato JSON e tratamento robusto de exceções de segurança.

---

## ⚙️ Funcionalidades Principais

- 🔐 **Autenticação e Autorização Stateless:** Emissão de tokens **JWT (JSON Web Token)** no login com tempo de expiração.
- 🔑 **Criptografia de Senhas:** Proteção de senhas com algoritmo **BCrypt** (`PasswordEncoder`).
- 👥 **Controle de Acesso Baseado em Perfis (RBAC):** Restrições de acesso diferenciadas para `ROLE_ADMIN` e `ROLE_SOLICITANTE`.
- 🐶 **Gestão de Pets:** Cadastro, listagem, atualização e exclusão de animais para adoção.
- 📩 **Solicitações de Adoção:** Submissão de pedidos de adoção por parte dos usuários e gerenciamento de status pelo administrador.
- 🚨 **Solicitações de Resgate:** Registro de denúncias/pedidos de resgate de animais em situação de rua.
- 🗄️ **Persistência Relacional:** Mapeamento Objeto-Relacional (ORM) com Spring Data JPA e banco de dados MySQL.
- 📑 **Documentação Automática:** Swagger UI totalmente integrado com suporte ao cabeçalho `Authorization: Bearer <token>`.

---

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java 17
- **Framework Principal:** Spring Boot 3.x
- **Módulos do Spring:**
    - **Spring Boot Starter Web:** Criação de controllers REST e manipulação de requisições/respostas HTTP.
    - **Spring Security:** Proteção da aplicação, filtros de autenticação e controle de rotas por perfil.
    - **Spring Data JPA:** Abstração da camada de dados e integração via Hibernate com o MySQL.
- **Banco de Dados:** MySQL 8.x
- **Segurança:** Auth0 Java JWT & BCrypt Password Encoder
- **Documentação:** Springdoc OpenAPI 3 (Swagger UI)
- **Gerenciador de Build & Dependências:** Apache Maven

---

## 🔒 Arquitetura e Segurança (RBAC & JWT)

A segurança da aplicação opera de forma **stateless**. A cada requisição feita a um endpoint protegido, o filtro `JwtAuthenticationFilter` intercepta o cabeçalho HTTP `Authorization`, valida a assinatura do token Bearer e insere as credenciais do usuário e suas autorizações (`Authorities`) no contexto do Spring Security.

### Perfis de Acesso:
* **`ROLE_SOLICITANTE` (Usuário comum / Adotante / Denunciante):**
    * Pode visualizar pets disponíveis para adoção (`GET /v1/pets/disponiveis`).
    * Pode cadastrar solicitações de adoção (`POST /v1/solicitacoes-adocao`) e resgate (`POST /v1/solicitacoes-resgate`) — Retorno **`201 Created`**.
    * **Restrições:** Tentativas de cadastrar pets ou alterar status de solicitações retornam **`403 Forbidden`**.
* **`ROLE_ADMIN` (Administrador da ONG / Sistema):**
    * Possui acesso pleno a todas as operações de escrita, atualização, exclusão e alteração de status (`200 OK` / `201 Created` / `204 No Content`).

### Códigos de Erro Tratados pela Segurança:
* **`401 Unauthorized`:** Token ausente, expirado ou inválido nas rotas protegidas.
* **`403 Forbidden`:** Token válido, porém o usuário não possui o perfil exigido para aquele endpoint.

---

## 📋 Contrato de Endpoints da API

- **POST /v1/auth/login** — Pública | Retorno: **`200 OK`** (retorna Token JWT) | Erro: **`401 Unauthorized`**
- **POST /v1/auth/register** — Pública | Retorno: **`201 Created`** | Erro: **`400 Bad Request`**
- **GET /v1/pets/disponiveis** — Pública | Retorno: **`200 OK`** | Erro: **`500 Internal Error`**
- **GET /v1/pets/{id}** — Autenticado | Retorno: **`200 OK`** | Erro: **`404 Not Found`**
- **POST /v1/pets** — **`ROLE_ADMIN`** | Retorno: **`201 Created`** | Erro: **`401 / 403 Forbidden`**
- **PUT /v1/pets/{id}** — **`ROLE_ADMIN`** | Retorno: **`200 OK`** | Erro: **`401 / 403 / 404`**
- **DELETE /v1/pets/{id}** — **`ROLE_ADMIN`** | Retorno: **`204 No Content`** | Erro: **`401 / 403 / 404`**
- **POST /v1/solicitacoes-adocao** — **`ROLE_SOLICITANTE`** / **`ADMIN`** | Retorno: **`201 Created`** | Erro: **`400 / 401 Unauthorized`**
- **PUT /v1/solicitacoes-adocao/{id}/status** — **`ROLE_ADMIN`** | Retorno: **`200 OK`** | Erro: **`401 / 403 Forbidden`**
- **POST /v1/solicitacoes-resgate** — **`ROLE_SOLICITANTE`** / **`ADMIN`** | Retorno: **`201 Created`** | Erro: **`400 / 401 Unauthorized`**
- **PUT /v1/solicitacoes-resgate/{id}/status** — **`ROLE_ADMIN`** | Retorno: **`200 OK`** | Erro: **`401 / 403 Forbidden`**

---

## 🚀 Pré-requisitos e Configuração do Banco de Dados

### 1. Pré-requisitos
- Java JDK 17 instalado.
- MySQL Server (versão 8.0 ou superior) em execução localmente na porta 3306.
- Apache Maven (ou utilize o wrapper `./mvnw` do projeto).

### 2. Configuração do MySQL (`application.properties`)
No MySQL Workbench ou terminal MySQL, crie a base de dados:
`CREATE DATABASE adotech_db;`

Abra o arquivo `src/main/resources/application.properties` no projeto e substitua as credenciais de acesso de acordo com o seu ambiente local:

`spring.datasource.url=jdbc:mysql://localhost:3306/adotech_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC`
`spring.datasource.username=SEU_USUARIO_MYSQL`
`spring.datasource.password=SUA_SENHA_MYSQL`

`spring.jpa.hibernate.ddl-auto=update`
`spring.jpa.show-sql=true`
`spring.jpa.properties.hibernate.format_sql=true`

`api.security.token.secret=${JWT_SECRET:minhaChaveSecretaSuperSeguraAdoTech2026}`

---

## 💻 Como Executar a Aplicação

1. Acesse a pasta raiz do projeto no terminal:
   `cd adotech-api`

2. Compile o projeto e baixe as dependências do Maven:
   `mvn clean install`

3. Execute a aplicação Spring Boot:
   `mvn spring-boot:run`

A aplicação iniciará na porta padrão 8080: `http://localhost:8080`

---

## 📖 Documentação Interativa (Swagger UI)

Com a aplicação rodando no seu computador, acesse a documentação dinâmica no navegador através do link:

**http://localhost:8080/swagger-ui.html**

### Passo a passo para testar endpoints protegidos no Swagger:
1. Expanda a seção **Auth** e execute o endpoint `POST /v1/auth/login` informando usuário e senha válidos.
2. Copie a string do token JWT retornada na resposta.
3. No topo da página do Swagger, clique no botão **Authorize** (ícone de cadeado).
4. No campo de texto, digite ou cole o token JWT e clique em **Authorize**.
5. Agora todos os testes realizados na interface enviarão o token de autenticação automaticamente.

---

## 👥 Equipe de Desenvolvimento
- Ermerson Rafael
- Nivaldo Arthur
- Ronaldo Gomes

---
