# 🚀 Order Management API

API REST para gerenciamento de pedidos desenvolvida com **Java e Spring Boot**, com autenticação baseada em **JWT**, controle de estoque e regras de negócio reais.

---

## 🧠 Objetivo

Simular um sistema de pedidos semelhante a aplicações de e-commerce, aplicando boas práticas de backend, segurança com JWT e modelagem de dados com múltiplas entidades relacionadas.

---

## 🛠️ Tecnologias

* Java 17
* Spring Boot
* Spring Security
* JWT (JSON Web Token)
* PostgreSQL
* Spring Data JPA (Hibernate)
* Maven
* Bean Validation

---

## 🧱 Arquitetura

```text
controller → service → repository → database
```

---

## 📦 Modelagem

### Entidades principais

* **User**
* **Product**
* **Order**
* **OrderItem**

### Relacionamentos

* User → Order (1:N)
* Order → OrderItem (1:N)
* Product → OrderItem (1:N)

---

## 🔐 Autenticação

A API utiliza autenticação baseada em JWT.

### 🔑 Login

```http
POST /auth/login
```

### 📥 Body

```json
{
  "email": "usuario@email.com",
  "password": "123456"
}
```

### 📤 Resposta

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

### 📌 Uso do token

Envie no header das requisições protegidas:

```text
Authorization: Bearer SEU_TOKEN
```

---

## ⚙️ Funcionalidades

### 👤 Usuários

* Cadastro de usuário
* Criptografia de senha com BCrypt

---

### 🛍️ Produtos

* Cadastro de produtos
* Listagem de produtos
* Atualização e remoção

---

### 📋 Pedidos

* Criação de pedidos com múltiplos itens
* Associação automática ao usuário autenticado
* Cálculo automático do valor total
* Listagem de pedidos

---

## 🧠 Regras de Negócio

* Não é permitido criar pedidos sem itens
* Validação de estoque antes da criação do pedido
* Redução automática do estoque ao criar pedido
* Cálculo automático do total com base nos itens
* Usuário só pode criar pedidos autenticados

---

## 📌 Endpoints

### 🔑 Auth

* `POST /auth/login`

---

### 👤 Users

* `POST /users`

---

### 🛍️ Products

* `POST /products`
* `GET /products`
* `GET /products/{id}`
* `PUT /products/{id}`
* `DELETE /products/{id}`

---

### 📦 Orders

* `POST /orders`

---

## ▶️ Como executar o projeto

### 1. Clonar repositório

```bash
git clone https://github.com/ian-schmechel/order-management-api.git
```

---

### 2. Criar banco de dados

```sql
CREATE DATABASE ordermanagement;
```

---

### 3. Configurar `application.properties`

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ordermanagement
spring.datasource.username=postgres
spring.datasource.password=SUA_SENHA

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

---

### 4. Executar aplicação

```bash
./mvnw spring-boot:run
```

---

## 🧪 Fluxo de uso

1. Criar usuário
2. Fazer login
3. Copiar token JWT
4. Criar produtos
5. Criar pedido autenticado

---

## 📈 Melhorias futuras

* Controle de roles (ADMIN / USER)
* Atualização de status do pedido
* Paginação e filtros avançados
* Documentação com Swagger (OpenAPI)
* Deploy em ambiente cloud

---

## 🧑‍💻 Autor

**Ian Schmechel de Oliveira**
GitHub: https://github.com/ian-schmechel
