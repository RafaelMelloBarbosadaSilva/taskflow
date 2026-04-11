# Taskflow Core

![Build](https://github.com/USER/REPO/actions/workflows/build.yml/badge.svg)
![Testes](https://github.com/USER/REPO/actions/workflows/test.yml/badge.svg)
![Deploy](https://github.com/USER/REPO/actions/workflows/deploy.yml/badge.svg)
![Coverage](https://img.shields.io/badge/coverage-JaCoCo-blue)

Projeto em Java para gerenciamento de tarefas, desenvolvido para a disciplina de Engenharia de Software.

---

## Objetivo

Implementar um sistema simples de gerenciamento de tarefas, aplicando conceitos como:

* organização em camadas
* gerenciamento de dependências com Maven
* testes unitários
* uso de mocks
* versionamento com Git
* automação com CI/CD (GitHub Actions)

---

## Tecnologias utilizadas

* Java 17
* Maven
* JUnit 5
* Mockito
* JaCoCo (cobertura de testes)
* GitHub Actions (CI/CD)

---

## Estrutura do projeto

```
src
├── main/java/br/com/taskflow
│   ├── exception
│   ├── model
│   ├── repository
│   └── service
└── test/java/br/com/taskflow
    └── service
```

---

## Funcionalidades implementadas

* Criar tarefa
* Listar tarefas
* Buscar tarefa por ID
* Atualizar tarefa
* Concluir tarefa
* Remover tarefa

---

## Testes

O projeto possui testes unitários utilizando JUnit 5, cobrindo:

* fluxo principal (casos de sucesso)
* tratamento de erros e exceções
* validação de regras de negócio

Além disso, foi utilizada a biblioteca Mockito quando necessário para simulação de comportamentos.

---

## Execução

### Compilar o projeto

```
mvn clean compile
```

### Executar os testes

```
mvn clean test
```

### Gerar cobertura de testes

```
mvn clean verify
```

Após isso, o relatório pode ser acessado em:

```
target/site/jacoco/index.html
```

---

## Pipeline CI/CD

O projeto possui um pipeline completo utilizando GitHub Actions, com as seguintes etapas:

* Build da aplicação
* Execução de testes unitários
* Geração de cobertura de código (JaCoCo)
* Armazenamento de artifacts (JAR e relatórios)
* Notificação via script
* Deploy automático no GitHub Pages

### Acesso ao deploy

O site gerado com relatórios pode ser acessado em:

```
https://rafaelmellobarbosadasilva.github.io/taskflow/
```

---

## Qualidade de código

* Testes automatizados garantindo confiabilidade
* Cobertura de código com JaCoCo
* Separação clara de responsabilidades (camadas)
* Pipeline automatizado garantindo integração contínua

---

## Integrantes

* Rafael Mello Barbosa da Silva
* Samuel Almeida Ralise

---

## Uso de Inteligência Artificial

Durante o desenvolvimento, ferramentas de IA foram utilizadas como apoio para:

* sugerir a estrutura inicial do projeto
* revisar trechos de código
* propor cenários de testes
* apoiar a escrita da documentação
* revisar a organização do pipeline CI/CD

Os resultados gerados pela IA não foram utilizados de forma automática. Todas as sugestões foram analisadas, adaptadas e validadas manualmente antes de serem incorporadas ao projeto.

### Exemplos de prompts utilizados:

* "Sugira uma estrutura inicial para um sistema de gerenciamento de tarefas em Java com Maven."
* "Proponha cenários de testes unitários para operações de cadastro, busca, atualização e remoção de tarefas."
* "Ajude a revisar o workflow de CI/CD com testes, artifacts e deploy."
* "Sugira uma versão mais objetiva e clara para o README do projeto."

---

## Considerações finais

Este projeto simula um ambiente real de desenvolvimento, aplicando práticas modernas de engenharia de software, incluindo testes automatizados e integração contínua, com foco em qualidade, organização e automação.
