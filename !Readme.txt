 Пример показывающий:
 1) использование NamedParameterJdbcTemplate - более удобная альтернатива JdbcTemplate
 2) инициализацие DataSource через @Bean в @Configuration
PS. Для простоты в примере пробущен слой Сервиса

 Источники:
https://www.youtube.com/watch?v=cwmGcX5jVwE
https://github.com/dispikerton/jdbc/tree/master/src

// одна таблица в локальной бд
CREATE TABLE customer(
    id          BIGSERIAL       PRIMARY KEY,
    fio         TEXT            NOT NULL,
    phone       TEXT,
    address     TEXT,
    created     timestamp       DEFAULT now()
)

// запросы:
http://localhost:8080
POST
{
    "fio": "Иванов Николай",
    "phone": "89265552233",
    "address": "ул Горная"
}

GET
localhost:8080?id=1

PUT
http://localhost:8080
{
    "id": "1",
    "fio": "Петров Николай",
    "phone": "89265552244",
    "address": "ул Ленина"
}

DELETE
http://localhost:8080?id=1
