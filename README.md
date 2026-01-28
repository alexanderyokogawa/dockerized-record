# Dockerized Record — Java Moderno + Docker

Este projeto faz parte do **Módulo 1 – Fundamentos e Ambiente** do grupo de estudo e tem como objetivo validar, na prática, conceitos de **Java moderno**, **Maven** e **Docker**, sem uso de frameworks.

---

## 🎯 Objetivo do Exercício

Demonstrar, de forma simples e prática:

- Uso de **Java moderno (Java 21)**
- Uso de **records**
- Uso de **Pattern Matching com switch**
- Uso de **Text Blocks**
- Build da aplicação com **Maven**
- Criação de imagem **Docker multi-stage**
- Execução portátil via container

---

## 🧩 Descrição da Aplicação

A aplicação:

1. Cria um `record Product`
2. Classifica o produto por faixa de preço usando `switch` com Pattern Matching
3. Gera um **JSON fake** usando Text Blocks
4. Imprime o JSON no console

A aplicação **não utiliza Spring nem qualquer framework**, focando apenas nos fundamentos da JVM.

---

## 🛠️ Tecnologias Utilizadas

- **Java 21 (LTS)**
- **Maven 3.9+**
- **Docker**
- **JUnit 5**
- **Eclipse Temurin (JDK/JRE)**

---

## 📁 Estrutura do Projeto

```text
dockerized-record/
├─ Dockerfile
├─ .dockerignore
├─ pom.xml
├─ README.md
└─ src/
   ├─ main/
   │  └─ java/com/example/App.java
   └─ test/
      └─ java/com/example/AppTest.java
```

---

## ▶️ Executando Localmente (sem Docker)

### Pré-requisitos
- Java 21
- Maven

### Build
```bash
mvn clean package
```

### Execução
```bash
java -jar target/dockerized-record-1.0.0.jar
```

---

## 🧪 Executando os Testes

```bash
mvn test
```

---

## 🐳 Executando com Docker

### Build da imagem
```bash
docker build -t dockerized-record:1.0.0 .
```

### Execução do container
```bash
docker run --rm dockerized-record:1.0.0
```

---

## 📚 Aprendizados-Chave

- Java moderno não depende de frameworks
- `record` melhora clareza e imutabilidade
- Pattern Matching reduz boilerplate
- Text Blocks melhoram legibilidade
- Docker garante portabilidade real

---

## 👤 Autor

Projeto desenvolvido como parte de estudo prático por **Alexander Yokogawa**.
