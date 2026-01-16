# Processor Service

Микросервис для обработки событий студентов с использованием RabbitMQ, PostgreSQL и ClickHouse.

## Описание

Processor-service реализует два основных сценария:

1. **Сценарий 1**: Слушает очередь `events.raw` в RabbitMQ и записывает события в PostgreSQL
2. **Сценарий 2**: Предоставляет REST API endpoint для получения количества записей из PostgreSQL и записи агрегата в ClickHouse

## Технологический стек

- **Java 17**
- **Spring Boot 4.0.1**
- **PostgreSQL** - для хранения сырых событий студентов
- **ClickHouse** - для хранения агрегатов событий
- **RabbitMQ** - для очереди сообщений
- **Swagger/OpenAPI** - для документации API

## Структура проекта

```
src/
├── main/
│   ├── java/ru/rksp/Semenyako/
│   │   ├── config/          # Конфигурационные классы
│   │   ├── controller/      # REST контроллеры
│   │   ├── entity/          # Entity классы
│   │   ├── listener/        # RabbitMQ listeners
│   │   ├── repository/      # JPA репозитории
│   │   └── service/         # Бизнес-логика
│   └── resources/
│       ├── sql/             # SQL скрипты для инициализации БД
│       └── application.properties
├── docker-compose.yml       # Конфигурация Docker контейнеров
└── pom.xml                  # Maven зависимости
```

## Требования

- Java 17 или выше
- Maven 3.6+
- Docker и Docker Compose

## Установка и запуск

### 1. Клонирование репозитория

```bash
git clone <repository-url>
cd Semenyako
```

### 2. Запуск инфраструктуры (PostgreSQL, ClickHouse, RabbitMQ)

```bash
docker-compose up -d
```

Это запустит:
- PostgreSQL на порту `5432`
- ClickHouse на портах `8123` (HTTP) и `9000` (Native)
- RabbitMQ на портах `5672` (AMQP) и `15672` (Management UI)

### 3. Сборка и запуск приложения

```bash
mvn clean install
mvn spring-boot:run
```

Приложение будет доступно по адресу: `http://localhost:8080`

## API Endpoints

### POST /api/v1/events/count

Получает количество записей из PostgreSQL и записывает агрегат в ClickHouse.

**Пример запроса:**
```bash
curl -X POST http://localhost:8080/api/v1/events/count
```

**Ответ:**
```
Event count successfully saved to ClickHouse
```

## Swagger UI

После запуска приложения документация API доступна по адресу:
- Swagger UI: http://localhost:8080/swagger-ui.html
- API Docs: http://localhost:8080/api-docs

## Базы данных

### PostgreSQL

**Таблица:** `сырые_события_студентов`

| Колонка | Тип | Описание |
|---------|-----|----------|
| идентификатор | SERIAL | Первичный ключ |
| фамилия | VARCHAR(255) | Фамилия студента |
| имя | VARCHAR(255) | Имя студента |
| группа | VARCHAR(255) | Группа студента |
| дата_события | TIMESTAMP | Дата события |
| время_получения | TIMESTAMP | Время получения события |

### ClickHouse

**Таблица:** `агрегаты_событий_студентов`

| Колонка | Тип | Описание |
|---------|-----|----------|
| дата_и_время_записи | DateTime | Дата и время записи агрегата |
| количество_записей | UInt64 | Количество записей |

## RabbitMQ

**Очередь:** `events.raw`

Сервис автоматически создает очередь при запуске и слушает сообщения в формате JSON:

```json
{
  "surname": "Иванов",
  "name": "Иван",
  "group": "ИТ-21",
  "eventDate": "2024-01-15T10:30:00"
}
```

## Конфигурация

Основные настройки находятся в `src/main/resources/application.properties`:

```properties
# PostgreSQL
spring.datasource.url=jdbc:postgresql://localhost:5432/processor_db
spring.datasource.username=postgres
spring.datasource.password=postgres

# RabbitMQ
spring.rabbitmq.host=localhost
spring.rabbitmq.port=5672
spring.rabbitmq.username=guest
spring.rabbitmq.password=guest

# ClickHouse
clickhouse.url=jdbc:clickhouse://localhost:8123/processor_db
clickhouse.username=default
clickhouse.password=
```

## Тестирование

### Отправка сообщения в RabbitMQ

Используйте RabbitMQ Management UI (http://localhost:15672) или командную строку:

```bash
# Через RabbitMQ Management UI
# Перейдите в раздел "Queues" -> "events.raw" -> "Publish message"
# Отправьте JSON:
{
  "surname": "Петров",
  "name": "Петр",
  "group": "ИТ-22",
  "eventDate": "2024-01-15T14:00:00"
}
```

### Проверка записи в PostgreSQL

```bash
docker exec -it processor-postgres psql -U postgres -d processor_db
SELECT * FROM сырые_события_студентов;
```

### Проверка записи в ClickHouse

```bash
docker exec -it processor-clickhouse clickhouse-client
SELECT * FROM агрегаты_событий_студентов;
```

## Остановка сервисов

```bash
docker-compose down
```

Для полной очистки данных:

```bash
docker-compose down -v
```

## Разработка

### Структура пакетов

- `ru.rksp.Semenyako.config` - Конфигурация Spring (RabbitMQ, ObjectMapper)
- `ru.rksp.Semenyako.controller` - REST контроллеры
- `ru.rksp.Semenyako.entity` - Entity классы для JPA и ClickHouse
- `ru.rksp.Semenyako.listener` - RabbitMQ listeners
- `ru.rksp.Semenyako.repository` - JPA репозитории
- `ru.rksp.Semenyako.service` - Бизнес-логика сервисов

## Автор

Semenyako Stepan Danilovich
