# Water System — система учёта водоснабжения

Учебный проект по дисциплине «Введение в DevSecOps». Система из трёх сервисов за API Gateway.

## Архитектура

- **API Gateway** (nginx, порт 8080) — маршрутизация, лимит 5 запросов/с, 404 на чужие адреса
- **clients-service** — абоненты (`/api/clients`)
- **water-requests-service** — заявки на воду (`/api/water-requests`), кэш в Redis
- **notify-service** — уведомления (`/api/notifications`), пишет в лог
- **PostgreSQL** — БД `water` (таблицы `clients`, `water_requests`)
- **Redis** — кэш списка заявок

Схемы C4: [`docs/architecture.md`](docs/architecture.md)

## Быстрый старт

1. Скопируй `.env.example` в `.env` и заполни:
   ```bash
   cp .env.example .env
   chmod 600 .env
   nano .env
