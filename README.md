# TrilhaIA — Etapa RF01 e RF05

Esta versão do repositório contém somente os requisitos atribuídos a esta etapa:

- **RF01:** cadastro e consulta de colaboradores e cursos (`core-service`, módulo `cadastro`).
- **RF05:** registro e acompanhamento de solicitações de treinamento (`core-service`, módulo `treinamento`).

Os requisitos **RF02, RNF02, RF03 e RF04 foram removidos desta versão** para permitir commits e pull requests por etapa.

## Como executar

Pré-requisitos: Docker e Docker Compose.

```bash
docker compose up --build
```

| Componente | Endereço |
|---|---|
| Frontend | http://localhost:3000 |
| API Gateway | http://localhost:8080/api (cabeçalho `X-API-Key: facens-demo`) |
| RabbitMQ Management | http://localhost:15672 (usuário/senha: `trilhaia`) |

## RF01 — Cadastro e consulta

Permite cadastrar e consultar colaboradores e cursos. Os dados são persistidos no PostgreSQL.

Endpoints principais:

- `GET/POST /api/colaboradores`
- `GET/POST /api/cursos`

## RF05 — Acompanhamento de solicitações

Permite registrar uma solicitação e consultar a lista ou os detalhes das solicitações. O status inicial é `PENDENTE`; as atualizações posteriores são recebidas pelo consumidor de eventos na fila `core.treinamento.status`.

Endpoints principais:

- `POST /api/treinamentos`
- `GET /api/treinamentos`
- `GET /api/treinamentos/{id}`

**Escopo desta etapa:** a publicação assíncrona para treinamento do modelo, a outbox e o worker não estão incluídos, pois pertencem ao RNF02/RF02. Portanto, nesta versão isolada, uma solicitação permanece `PENDENTE` até que um produtor externo envie eventos de status.

## Estrutura

- `core-service`: aplicação principal, com os módulos `cadastro` e `treinamento`.
- `gateway`: entrada HTTP com chave de API e roteamento para o core.
- `frontend`: telas de cadastro, consulta e acompanhamento.
- `postgres`: persistência dos dados.
- `rabbitmq`: recebe os eventos de status usados pelo RF05.
