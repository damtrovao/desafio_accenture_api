# API Tests com Cucumber + Rest-Assured

Este projeto contém testes automatizados de API utilizando **Cucumber (BDD)**, **Rest-Assured**, **JUnit 5** e relatórios com **Allure**.  
O objetivo é validar o fluxo da **BookStore API (DemoQA)**, conforme desafio proposto.

---

## Tecnologias utilizadas

- [Java 21](https://openjdk.org/projects/jdk/21/)  
- [Maven](https://maven.apache.org/)  
- [JUnit 5](https://junit.org/junit5/)  
- [Cucumber 7](https://cucumber.io/)  
- [Rest-Assured](https://rest-assured.io/)  
- [Allure Reports](https://docs.qameta.io/allure/)  

---

## Estrutura do projeto

```
src/test/java/com/br/agency/
├─ core/        → Configurações, specs de request/response, contexto de cenário
├─ hooks/       → Hooks globais (setup/teardown por cenário)
├─ runners/     → Runner do Cucumber (JUnit 5)
└─ steps/       → Implementação dos passos (Step Definitions)

src/test/resources/
├─ config/      → Propriedades por ambiente (local, dev, qa…)
└─ features/    → Cenários em Gherkin (.feature)
```

---

## Configuração

### Pré-requisitos
- Java 21 instalado  
- Maven 3.9+ instalado  

### Instalar dependências
```bash
mvn clean install -DskipTests
```

---

## Executando os testes

### Rodar todos os cenários (ambiente local)
```bash
mvn test
```

### Selecionar ambiente
```bash
mvn -Dtest.env=qa test
```

### Filtrar por tags
```bash
mvn test -Dcucumber.filter.tags="@bookstore"
```

---

## Relatórios Allure

Gerar relatório:
```bash
mvn allure:report
```

Visualizar relatório interativo:
```bash
mvn allure:serve
```
