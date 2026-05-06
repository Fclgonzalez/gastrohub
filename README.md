# GastroHub API

Sistema de gerenciamento de restaurantes desenvolvido como parte do **Tech Challenge - Pós Tech**.  
O projeto foi construído em **Java com Spring Boot**, utilizando boas práticas de arquitetura, SOLID e orientação a objetos.

A aplicação permite o cadastro, atualização, exclusão e busca de usuários, além de autenticação e gerenciamento de papéis (roles).

---

## 🚀 Funcionalidades

- Cadastro de usuários (com validação de unicidade de e-mail).
- Atualização de informações do usuário.
- Alteração de senha em endpoint separado.
- Exclusão de usuários.
- Busca de usuários por nome.
- Autenticação via login e senha (retorna JWT).
- Atribuição de papéis (ADMIN, OWNER, CLIENT).
- Registro da data da última alteração.
- Tratamento de erros padronizado com **ProblemDetail (RFC 7807)**.
- Documentação dos endpoints com **Swagger/OpenAPI**.

---

## 📂 Estrutura do Projeto

- **Spring Boot** para o backend.
- **Banco de dados relacional** (MySQL ou PostgreSQL).
- **Docker Compose** para orquestração da aplicação e banco.
- **Swagger** para documentação dos endpoints.
- **Postman Collection** para testes dos principais cenários.

---

## 🐳 Execução com Docker Compose

### Passo a passo

1. Clone o repositório:
   ```bash
   git clone https://github.com/Fclgonzalez/gastrohub.git
   cd gastrohub
    ```
2. Inicie os containers: 
   ```bash
   docker-compose -f docker/docker-compose.yml up --build
   ```
3. Acesse a documentação da aplicação:
   - Swagger: `http://localhost:8080/swagger-ui.html`

3. Utilize a coleção do Postman para testar:
   - Postman Collection: `src/main/resources/GastroHub.postman_collection.json`