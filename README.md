# Taskflow Core

Projeto em Java para gerenciamento de tarefas, desenvolvido para a disciplina de Engenharia de Software.

## Objetivo

Implementar um sistema simples de gerenciamento de tarefas, aplicando conceitos como:

- organização em camadas
- gerenciamento de dependências com Maven
- testes unitários
- uso de mocks
- versionamento com Git
- automação com GitHub Actions

## Tecnologias utilizadas

- Java 17
- Maven
- JUnit 5
- Mockito
- JaCoCo
- GitHub Actions

## Estrutura do projeto

```text
src
├── main/java/br/com/taskflow
│   ├── exception
│   ├── model
│   ├── repository
│   └── service
└── test/java/br/com/taskflow
    └── service
Funcionalidades implementadas
criar tarefa
listar tarefas
buscar tarefa por id
atualizar tarefa
concluir tarefa
remover tarefa
Execução

Para compilar o projeto:

mvn clean compile

Para executar os testes:

mvn clean test

Para gerar cobertura:

mvn clean verify
Pipeline CI/CD

O projeto possui pipeline com:

build
testes unitários
cobertura de código
geração de artifacts
deploy
notificação
Integrantes
Rafael Mello Barbosa da Silva
SAMUEL ALMEIDA RALISE

Sobre o uso de IA

Durante o desenvolvimento, ferramentas de IA foram utilizadas como apoio para:

sugerir a estrutura inicial do projeto
revisar trechos de código
propor cenários de testes
apoiar a escrita da documentação
revisar a organização do pipeline CI/CD

Os resultados gerados pela IA não foram utilizados de forma automática. Todas as sugestões foram analisadas, adaptadas e validadas manualmente antes de serem incorporadas ao projeto.

Exemplos de prompts utilizados:

"Sugira uma estrutura inicial para um sistema de gerenciamento de tarefas em Java com Maven."
"Proponha cenários de testes unitários para operações de cadastro, busca, atualização e remoção de tarefas."
"Ajude a revisar o workflow de CI/CD com testes, artifacts e deploy."
"Sugira uma versão mais objetiva e clara para o README do projeto."