# Презентация Water System

1. **Титул**: Water System — учёт водоснабжения, автор, группа
2. **Предметная область**: абоненты, заявки на воду, уведомления
3. **Архитектура (C4 Container)**: gateway → 3 сервиса → PostgreSQL/Redis
4. **Сервисы**:
   - clients-service — `/clients`
   - water-requests-service — `/water-requests` + Redis
   - notify-service — `/notifications`
5. **Gateway**: nginx, лимит 5 r/s, 404 на чужие адреса
6. **Docker Compose**: 6 контейнеров, `up -d --build`
7. **Демо**: curl-запросы, `scripts/check.sh`
8. **CI/CD**: GitHub Actions — сборка 4 образов
9. **Безопасность**: `.env` 600, пароли только в env, чек-лист
10. **Git-процесс**: ветки feature → develop → main, PR, релиз v1.0.0
11. **Итоги и чему научился**
