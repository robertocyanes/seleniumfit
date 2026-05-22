# 🔴 SeleniumFit

Sistema desenvolvido para gerenciamento de academia com foco em qualidade de software, automação de testes, arquitetura backend e validação contínua.

O projeto foi criado aplicando boas práticas de desenvolvimento Java, testes automatizados e conceitos de Quality Assurance (QA), simulando um ambiente próximo ao mercado profissional.

---

## 🔴 Objetivo

Construir uma API REST robusta para gerenciamento de:

- Alunos
- Matrículas
- Treinos
- Regras de negócio
- Validações
- Tratamento global de exceções
- Testes automatizados

Além do backend, o projeto possui foco em automação e garantia de qualidade.

---

## 🔴 Tecnologias Utilizadas

### Backend

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven
- Lombok
- MapStruct
- Validation API

### 🔴 Qualidade e Testes

- JUnit 5
- Mockito
- MockMvc
- Selenium WebDriver
- Testes Unitários
- Testes de Integração
- Testes Regressivos
- Testes Progressivos
- QA Automation

---

## 🔴 Estrutura do Projeto

```text
src/
 ├── main/
 │    ├── controller/
 │    ├── service/
 │    ├── repository/
 │    ├── entity/
 │    ├── dto/
 │    ├── mapper/
 │    ├── exception/
 │    └── config/
 │
 └── test/
      ├── unit/
      └── integration/
```

---

## 🔴 Arquitetura

O projeto segue separação em camadas:

### Controller

Responsável por expor endpoints REST.

### Service

Contém regras de negócio.

### Repository

Comunicação com banco de dados.

### DTO

Transferência de dados entre API e cliente.

### Mapper

Conversão entre entidades e DTOs.

### Exception Handler

Centralização de tratamento de erros.

---

## 🔴 Qualidade de Software (QA)

O projeto foi construído aplicando conceitos de Engenharia de Qualidade:

### Testes Unitários

Validação isolada das regras de negócio.

Exemplos:

- AlunoService
- TreinoService
- MatriculaService
- Exception Handler

Objetivos:

- Garantir funcionamento correto
- Detectar falhas rapidamente
- Facilitar manutenção

---

### 🔴 Testes de Integração

Validação completa entre camadas.

Cobertura:

- Controller + Service
- Service + Repository
- Fluxo completo da API

Objetivo:

Garantir que componentes funcionem corretamente em conjunto.

---

### 🔴 Testes Regressivos

Aplicados para garantir que novas implementações não quebrem funcionalidades existentes.

Benefícios:

- Segurança em refatorações
- Evolução contínua
- Estabilidade da aplicação

---

### 🔴 Testes Progressivos

Executados conforme novas funcionalidades são adicionadas.

Objetivo:

- Validar evolução do sistema
- Confirmar compatibilidade entre versões
- Garantir crescimento sustentável do projeto

---

## 🔴 Automação Web com Selenium WebDriver

O projeto utiliza automação para validação funcional.

Tecnologias:

- Selenium WebDriver
- Element Locators
- Assertions
- Fluxos automatizados
- Simulação de comportamento do usuário

Objetivos:

- Redução de testes manuais
- Maior confiabilidade
- Execução repetitiva automatizada
- Maior velocidade de validação

---

## 🔴 Cobertura Técnica

Implementações incluídas:

- CRUD completo
- DTO Pattern
- Mapper Pattern
- Exception Handling
- API REST
- Arquitetura em camadas
- Testes automatizados
- QA Engineering
- Selenium Automation
- Integração contínua de validação

---

## Executando o Projeto

### Clonar

```bash
git clone https://github.com/robertocyanes/seleniumfit.git
```

### Entrar no projeto

```bash
cd seleniumfit
```

### Executar

```bash
mvn spring-boot:run
```

---

## Executando Testes

Testes unitários:

```bash
mvn test
```

Executar suíte completa:

```bash
mvn clean verify
```

---

## 🔴 Competências Demonstradas

Este projeto demonstra experiência prática em:

- Java Backend
- Spring Boot
- API REST
- Testes Automatizados
- QA Automation
- Selenium WebDriver
- JUnit
- Mockito
- Arquitetura em Camadas
- Boas práticas de desenvolvimento
- Integração entre componentes
- Validação contínua de software

---


Projeto desenvolvido para prática profissional, evolução técnica de portfólio em Desenvolvimento Backend e Analise e Testes de Qualidade de Software.

GitiHub: robertocyanes
