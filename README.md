
# Help Desk Management System

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white)
![Status](https://img.shields.io/badge/Status-Em%20desenvolvimento-yellow?style=for-the-badge)
![Version](https://img.shields.io/badge/Version-0.1.0-blue?style=for-the-badge)

## Sobre o projeto

O Help Desk Management System é um sistema de gerenciamento
de chamados e atendimentos, desenvolvido para centralizar
solicitações, organizar equipes de suporte e acompanhar
o ciclo de vida dos atendimentos.

O projeto busca solucionar problemas comuns em empresas
que realizam atendimentos de maneira descentralizada,
como perda de solicitações, ausência de histórico e
dificuldade no acompanhamento de chamados.

## Objetivo

Desenvolver uma aplicação completa, evoluindo
progressivamente de um sistema executado no terminal
até uma plataforma web, aplicando conceitos de engenharia
de software e boas práticas de desenvolvimento.

O projeto segue uma metodologia de desenvolvimento
incremental, na qual novas tecnologias e padrões de
arquitetura são introduzidos conforme as necessidades
do sistema.

## Funcionalidades implementadas

### Gerenciamento de usuários

- [x] Cadastro de usuários
- [x] Listagem de usuários
- [x] Geração automática de identificadores
- [x] Definição de perfis de usuários
- [x] Validação de dados
- [x] Controle de e-mails duplicados
- [x] Menu interativo no terminal
- [ ] Busca de usuários
- [ ] Atualização de usuários
- [ ] Desativação de usuários

### Gerenciamento de chamados

- [ ] Abertura de chamados
- [ ] Listagem de chamados
- [ ] Definição de prioridades
- [ ] Atribuição de atendentes
- [ ] Controle de status
- [ ] Histórico de atendimentos
- [ ] Pesquisa e filtros
- [ ] Relatórios de atendimento

## Perfis de usuários

| Perfil | Responsabilidade |
| --- | --- |
| Administrador | Gerenciar usuários e operações do sistema |
| Atendente | Receber, acompanhar e resolver chamados |
| Solicitante | Abrir e acompanhar solicitações |

## Tecnologias utilizadas

Atualmente, o projeto utiliza:

- Java
- Java Collections Framework
- Git e GitHub

## Conceitos aplicados

- Programação Orientada a Objetos (POO)
- Classes e objetos
- Construtores
- Enumerações
- Estruturas de repetição
- Estruturas condicionais
- Manipulação de coleções
- Validação de dados
- Versionamento de código

## Roadmap

- [X] V0.1 — Sistema funcional no terminal
- [ ] V0.2 — Arquitetura e organização do código
- [ ] V0.3 — Persistência com PostgreSQL e JDBC
- [ ] V0.4 — API REST com Spring Boot
- [ ] V0.5 — Testes automatizados e qualidade
- [ ] V0.6 — Autenticação e autorização
- [ ] V0.7 — Frontend com React e TypeScript
- [ ] V0.8 — Funcionalidades avançadas
- [ ] V0.9 — Docker, CI/CD e infraestrutura
- [ ] V1.0 — Publicação em produção

## Stack tecnológica planejada

### Backend

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- Spring Security
- JUnit
- Mockito

### Frontend

- React
- TypeScript

### Banco de dados

- PostgreSQL

### Infraestrutura

- Docker
- GitHub Actions

## Estado atual do projeto

O sistema encontra-se na primeira etapa de desenvolvimento,
utilizando Java puro e interação através do terminal.

Os dados são armazenados temporariamente em memória
durante a execução da aplicação.

A ausência de persistência é uma limitação intencional
desta etapa, que será resolvida nas próximas versões.

## Como executar

### Pré-requisitos

- Java Development Kit (JDK)
- Git
- Uma IDE compatível com Java

### Instalação

Clone o repositório:

```bash
git clone https://github.com/ThyagoOliveira-dev/helpdesk-management-system.git
```

Abra o projeto em sua IDE e execute a classe Main.java.

## Autor

**Thyago Oliveira**

Estudante de Engenharia de Software, com foco em
desenvolvimento backend, arquitetura de software
e construção de aplicações.

[GitHub](https://github.com/ThyagoOliveira-dev)
