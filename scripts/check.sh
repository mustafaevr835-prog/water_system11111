#!/usr/bin/env bash
set -e
BASE="http://localhost:8080"

echo "1. Проверка Gateway..."
curl -s -o /dev/null -w "%{http_code}\n" $BASE/api/clients/ | grep -q 200

echo "2. Создание клиента..."
ID=$(curl -s -X POST $BASE/api/clients/ -H "Content-Type: application/json" \
  -d '{"fullName":"Тест Тестов","phone":"+70000000000"}' | grep -o '"id":[0-9]*' | cut -d: -f2)
echo "client id=$ID"

echo "3. Создание заявки..."
curl -s -X POST $BASE/api/water-requests/ -H "Content-Type: application/json" \
  -d "{\"clientId\":$ID,\"address\":\"ул. Воды 1\",\"waterType\":\"cold\",\"volume\":10.5,\"done\":false}" > /dev/null

echo "4. Проверка 404..."
curl -s -o /dev/null -w "%{http_code}\n" $BASE/api/unknown | grep -q 404

echo "OK: все проверки пройдены"
