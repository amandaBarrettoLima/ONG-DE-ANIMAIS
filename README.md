# 🐾 ONG Animais — Sistema de Gestão com Padrão Decorator

Aplicação web Java EE para gerenciamento de animais e abrigos de uma ONG, com foco didático na aplicação de padrões de projeto GoF: **Decorator**, **Command + Factory** e **Builder**.

---

## 📋 Sumário

- [Sobre o Projeto](#sobre-o-projeto)
- [Funcionalidades](#funcionalidades)
- [Padrões de Projeto](#padrões-de-projeto)
- [Arquitetura e Estrutura](#arquitetura-e-estrutura)
- [Tecnologias](#tecnologias)
- [Pré-requisitos](#pré-requisitos)
- [Configuração do Banco de Dados](#configuração-do-banco-de-dados)
- [Como Executar](#como-executar)
- [Autenticação](#autenticação)

---

## Sobre o Projeto

O sistema permite que voluntários e administradores de uma ONG cadastrem, consultem, atualizem e removam **animais** e **abrigos**, além de simular a composição de **serviços veterinários** (vacina, castração, microchip, banho e tosa) para cada animal com cálculo automático de custo — tudo isso usando o padrão **Decorator** de forma transparente.

---

## Funcionalidades

### Animais
- Cadastrar novo animal (nome, espécie, raça, idade, sexo, peso, cor, vacinado, data de entrada, abrigo)
- Consultar todos os animais
- Consultar animal por ID
- Atualizar dados do animal
- Deletar animal
- **Consultar serviços**: selecionar serviços (vacina, castração, microchip, banho e tosa) e ver descrição e custo total calculados dinamicamente

### Abrigos
- Cadastrar novo abrigo (nome, capacidade, endereço)
- Consultar todos os abrigos
- Consultar abrigo por ID
- Atualizar dados do abrigo
- Deletar abrigo

### Outras
- Listar animais **não vacinados**
- Login com dois perfis: administrador e usuário externo (banco de dados)
- Filtro de autenticação global protegendo todas as rotas

---

## Padrões de Projeto

### 1. Decorator (`package decorator`)

O núcleo da funcionalidade de serviços. Permite adicionar serviços a um animal em tempo de execução sem modificar suas classes.

```
ServicoAnimal (interface — Component)
│
├── AnimalBase          → componente concreto, custo base R$ 0,00
│
└── ServicoDecorator    → decorator abstrato (mantém referência ao ServicoAnimal)
    ├── VacinaDecorator       → + R$ 80,00
    ├── CastracaoDecorator    → + R$ 250,00
    ├── MicrochipDecorator    → + R$ 120,00
    └── BanhoDecorator        → + R$ 60,00
```

**`ServicoAnimalFactory`** monta a cadeia de decorators a partir dos parâmetros da requisição HTTP:

```java
ServicoAnimal servico = ServicoAnimalFactory.montar(animal, vacina, castracao, microchip, banho);
// Ex: Animal + Vacina + Banho → "Rex + Vacina + Banho e Tosa | R$ 140,00"
```

---

### 2. Command + Factory (`package br.com.commandfactory.controller`)

Cada operação (cadastrar, atualizar, deletar, consultar) é encapsulada em uma classe `Action` que implementa a interface `ICommand`. A `ActionFactory` centraliza a criação dessas actions com base no parâmetro recebido na requisição.

```java
// Servlet ManterAnimal
ICommand action = ActionFactory.criarAnimalAction(request.getParameter("action"));
String pagina   = action.executar(request, response);
```

Actions disponíveis para Animal: `Cadastra`, `Atualiza`, `EfetivaAtualiza`, `Deleta`, `ConsultaById`, `ConsultaTodos`, `ConsultaServicos`.

---

### 3. Builder (`package model`)

Os modelos `Animal`, `Abrigo` e `Endereco` utilizam o padrão Builder para construção legível e segura de objetos:

```java
Animal animal = Animal.builder()
    .idAnimal(1)
    .nomeAnimal("Rex")
    .especie("Cão")
    .vacinado(false)
    .build();
```

---

### 4. Strategy / DIP — Autenticação (`package auth`)

A interface `IAutenticador` permite duas estratégias de autenticação sem acoplamento:

- **`AutenticadorAdmin`**: credenciais fixas em memória (admin / ong2026)
- **`AutenticadorExterno`**: consulta ao banco de dados com senha hash SHA-256

---

## Arquitetura e Estrutura

```
src/java/
├── auth/                          # Autenticação (Strategy + DIP)
│   ├── IAutenticador.java
│   ├── AutenticadorAdmin.java
│   ├── AutenticadorExterno.java
│   └── ResultadoAutenticacao.java
│
├── br/com/commandfactory/controller/   # Command + Factory
│   ├── ICommand.java
│   ├── ActionFactory.java
│   ├── CadastraAnimalAction.java
│   ├── ConsultaServicosAnimalAction.java
│   └── ... (demais Actions)
│
├── controller/                    # Servlets e Filtros
│   ├── Login.java
│   ├── ManterAnimal.java
│   ├── ManterAbrigo.java
│   └── FiltroAutenticacao.java
│
├── DAO/                           # Acesso a dados (JDBC)
│   ├── IAnimalDAO.java / AnimalDAO.java
│   └── IAbrigoDAO.java / AbrigoDAO.java
│
├── decorator/                     # Padrão Decorator
│   ├── ServicoAnimal.java         # Component (interface)
│   ├── AnimalBase.java            # ConcreteComponent
│   ├── ServicoDecorator.java      # Decorator abstrato
│   ├── VacinaDecorator.java
│   ├── CastracaoDecorator.java
│   ├── MicrochipDecorator.java
│   ├── BanhoDecorator.java
│   └── ServicoAnimalFactory.java  # Factory dos decorators
│
├── model/                         # Entidades (Builder)
│   ├── Animal.java
│   ├── Abrigo.java
│   └── Endereco.java
│
└── util/
    └── Conexao.java               # Factory de conexão JDBC

web/
├── index.html                     # Dashboard principal
├── login.jsp
├── erro.jsp
├── naoVacinados.jsp
├── resultado*.jsp                 # Views de resultado de cada operação
├── modals/                        # Formulários em modais HTML
│   ├── modalCadastraAnimal.html
│   ├── modalServicosAnimal.html
│   └── ...
└── css/
    └── estilo.css
```

---

## Tecnologias

| Camada | Tecnologia |
|--------|-----------|
| Linguagem | Java 17+ |
| Plataforma web | Java EE (Servlets, JSP, Filters) |
| Banco de dados | MySQL 8+ |
| Driver JDBC | mysql-connector-j 9.2.0 |
| Build / IDE | Apache NetBeans + Ant |
| Deploy | Apache Tomcat 10+ |
| Frontend | HTML5, CSS3 (custom), Bootstrap (modais) |

---

## Pré-requisitos

- JDK 17 ou superior
- Apache Tomcat 10+
- MySQL 8+
- Apache NetBeans (recomendado) ou qualquer IDE com suporte a projetos Ant

---

## Configuração do Banco de Dados

1. Crie o banco e a tabela de usuários no MySQL:

```sql
CREATE DATABASE ong_animais CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE ong_animais;

CREATE TABLE usuarios (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    login      VARCHAR(100) NOT NULL UNIQUE,
    senha      CHAR(64) NOT NULL   -- SHA2-256
);

-- Exemplo de usuário externo (senha: "123456")
INSERT INTO usuarios (login, senha)
VALUES ('voluntario', SHA2('123456', 256));
```

2. Crie também as tabelas `animais`, `abrigos` e `enderecos` conforme o modelo de dados utilizado pelos DAOs.

3. Ajuste as credenciais em `src/java/util/Conexao.java` se necessário (padrão: `root` / senha vazia, porta 3306).

---

## Como Executar

### Via NetBeans

1. Abra o projeto `ong_animais` no NetBeans.
2. Configure um servidor Tomcat 10 em **Tools → Servers**.
3. Clique em **Run Project (F6)** — o NetBeans compilará, fará o deploy e abrirá o browser.

### Via linha de comando (Ant + Tomcat)

```bash
# Compilar e gerar o WAR
ant clean build

# Copiar o WAR para o Tomcat
cp dist/ong_animais.war $CATALINA_HOME/webapps/

# Iniciar o Tomcat
$CATALINA_HOME/bin/startup.sh
```

Acesse: `http://localhost:8080/ong_animais/`

---

## Autenticação

O sistema possui dois perfis de acesso, selecionados na tela de login:

| Perfil | Login | Senha | Validação |
|--------|-------|-------|-----------|
| Administrador | `admin` | `ong2026` | Em memória (`AutenticadorAdmin`) |
| Usuário externo | (cadastrado no BD) | (qualquer) | Banco de dados, hash SHA-256 (`AutenticadorExterno`) |

Um `FiltroAutenticacao` (anotado com `@WebFilter("/*")`) intercepta todas as requisições e redireciona para o login caso não haja sessão ativa. Rotas liberadas sem autenticação: `/Login`, `login.jsp` e arquivos CSS.
