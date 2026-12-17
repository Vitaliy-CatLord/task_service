# Task Service (тестовое задание)

REST-сервис управления задачами: Java 21, Spring Boot 3.3, Spring Data JPA, PostgreSQL, Kafka (Spring Kafka). Всё поднимается через Docker Compose.

## Состав

| Компонент | Описание |
|---|---|
| Приложение | Java 21, Spring Boot 3.3, Maven |
| БД | PostgreSQL 16 |
| Брокер | Kafka |

## Модель данных

- `task`: id, наименование (name), описание (description), исполнитель (agent), статус (NEW / IN_PROGRESS / DONE)
- `user`: id, имя (name), почта (email)

## REST API

| Метод | Путь | Назначение |
|---|---|---|
| GET | `/api/tasks?page=0&size=20&sort=id,asc` | список задач с пагинацией |
| GET | `/api/tasks/{id}` | задача по id |
| POST | `/api/tasks` | создание задачи |
| POST | `/api/tasks/{taskId}/assing/{agentId}` | назначение исполнителя |
| PATCH | `/api/tasks/{id}/status` | смена статуса |
| POST | `/api/users` | создание пользователя |
| GET | `/api/users` | список пользователей |

## Запуск

```bash
docker compose up --build
```

Приложение поднимется на `http://localhost:8080`, Postgres на `5432`, Kafka на `9092` (внутри сети) и `29092` (с хоста).


## Как устроены события

1. `TaskService` внутри транзакции публикует доменное событие через `ApplicationEventPublisher`.
2. `TaskEventPublisher` слушает его с `@TransactionalEventListener(phase = AFTER_COMMIT)` и отправляет сообщение в Kafka.
3. Событие в топик попадает только после успешного коммита — в Kafka не утечёт событие откатившейся транзакции.
4. Ключ сообщения — `taskId`, поэтому события по одной задаче приходят в партицию в исходном порядке.

## Нефункциональные требования (до 10k пользователей, до 100k задач)

- **Индексы**: `idx_tasks_status` и `idx_tasks_agent_id` — выборки с фильтрацией по статусу и исполнителю; по умолчанию пагинация идёт по `id` (индекс первичного ключа).
- **Ресурсы**: запрос задачи не тянет пользователя, если исполнитель не назначен (LAZY-связь).
