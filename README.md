# Agenda Telefónica API

API REST desenvolvida em **Java** utilizando **Spring Boot** para simular uma agenda telefónica.
O sistema permite gerir **contactos**, **mensagens** e **chamadas**, simulando funcionalidades básicas de um telemóvel.

---

##  Tecnologias Utilizadas

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* Maven
* Banco de dados relacional ( MySQL)

---

##  Funcionalidades

A API possui três módulos principais:

### Contactos

Permite gerir os contactos da agenda.

Operações disponíveis:

* Criar contacto
* Listar contactos
* Buscar contacto por ID
* Atualizar contacto
* Remover contacto

---

### Mensagens

Simula o envio e gestão de mensagens entre contactos.

Operações disponíveis:

* Enviar mensagem
* Listar mensagens
* Buscar mensagens por contacto
* Atualizar mensagens
* Apagar mensagem

---

### Chamadas

Permite registar chamadas feitas ou recebidas.

Operações disponíveis:

* Registar chamada
* Listar chamadas
* Consultar histórico de chamadas(efetuada e recebida)
* Apagar registo de chamada

---

## Estrutura do Projeto

A estrutura segue boas práticas de desenvolvimento com **Spring Boot**.

src/main/java

```
controller   -> Endpoints da API
service      -> Regras de negócio
repository   -> Acesso à base de dados
entity        -> Entidades do sistema
dto          -> Objetos de transferência de dados
```

---

## ⚙ Como Executar o Projeto

### Clonar o repositório

```
git clone https://github.com/HackerSkon/agenda-telefonica-api.git
```

###  Entrar no diretório do projeto

```
cd agenda-telefonica-api
```

### 3️⃣ Executar a aplicação

Usando Maven:

```
mvn spring-boot:run
```

Ou executar a classe principal do projeto.

---

##  Endpoints Principais


## Objetivo do Projeto

Este projeto foi desenvolvido com fins **educacionais e de prática**, com o objetivo de:

* Praticar desenvolvimento de APIs REST
* Aplicar conceitos de arquitetura em **Spring Boot**
* Simular funcionalidades de uma agenda telefónica
* Construir portfólio para projetos backend

---

##  Autor

Desenvolvido por **Rudilson Garcia**

GitHub:
https://github.com/HackerSkon
