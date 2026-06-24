# Gerenciador de Tarefas com Quarkus

Projeto acadêmico desenvolvido para a disciplina de **Materiais**, no curso de **Análise e Desenvolvimento de Sistemas (3º período)** do **IMEPAC - Araguari/MG**.

O projeto apresenta uma API REST simples para gerenciar tarefas e tem como objetivo praticar o framework **Quarkus** e compará-lo, de forma introdutória, ao Spring Boot.

## Tecnologias

- Java 21
- Quarkus 3.37
- Maven Wrapper
- Hibernate ORM com Panache
- Banco de dados H2 em memória
- REST com JSON (Jackson)

## Funcionalidades

Cada tarefa possui `id`, `titulo`, `descricao` e `concluida`. A API implementa as operações CRUD:

| Método | Endpoint | Descrição |
| --- | --- | --- |
| `GET` | `/tarefas` | Lista todas as tarefas |
| `GET` | `/tarefas/{id}` | Busca uma tarefa por ID |
| `POST` | `/tarefas` | Cria uma tarefa |
| `PUT` | `/tarefas/{id}` | Atualiza uma tarefa |
| `DELETE` | `/tarefas/{id}` | Exclui uma tarefa |

## Como executar

### Pré-requisito

- Java 21 ou superior instalado.

### Execução em modo de desenvolvimento

No Windows, abra o PowerShell na pasta do projeto e execute:

```powershell
.\mvnw.cmd quarkus:dev
```

A aplicação ficará disponível em <http://localhost:8080>.

## Exemplos de uso

Criar uma tarefa:

```json
POST /tarefas
{
  "titulo": "Estudar Quarkus",
  "descricao": "Finalizar o CRUD de tarefas",
  "concluida": false
}
```

Resposta esperada:

```json
{
  "id": 1,
  "titulo": "Estudar Quarkus",
  "descricao": "Finalizar o CRUD de tarefas",
  "concluida": false
}
```

## Testes

Para executar os testes automatizados:

```powershell
.\mvnw.cmd clean test
```

O teste cobre a criação, consulta, atualização e exclusão de uma tarefa.

## Autor

**Newton Pinto Filho**  
Análise e Desenvolvimento de Sistemas - IMEPAC Araguari/MG
