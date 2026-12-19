# Архитектура Water System (C4)

## Context — контекст системы

```mermaid
C4Context
  Person(client, "Абонент", "Подаёт заявки на воду")
  System(water, "Water System", "Учёт водоснабжения")
  Rel(client, water, "HTTP :8080", "curl / браузер")
