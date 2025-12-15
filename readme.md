# Задача «Dockerfile»

Соберите ваш первый Docker-образ на основе приложения авторизации, которое вы писали во [втором домашнем задании](../../spring_boot_rest/task1/README.md). Возьмите только серверное приложение без html из прошлого задания. Для этого вы сначала напишете ваш Dockerfile, а затем для удобства, напишете манифест для docker-compose.

## Описание

**Шаг 1.** Сначала вам надо собрать jar-архив с вашим Spring Boot приложением. Для этого в терминале, в корне вашего проекта выполните команду:

Для gradle: `./gradlew clean build` (если пишет Permission denied, тогда сначала выполните `chmod +x ./gradlew`).

Для maven: `./mvnw clean package` (если пишет Permission denied, тогда сначала выполните `chmod +x ./mvnw`).

**Шаг 2.** Теперь можно начинать писать `Dockerfile`. Базовым образом возьмите `openjdk:8-jdk-alpine` и не забудьте открыть для Docker порт(`EXPOSE`), на котором работает ваше приложение.

**Шаг 3.** Добавьте собранный jar в ваш образ(`ADD`). Если вы собирали с помощью maven, тогда jar будет лежать в папке `target`, а если gradle — в `build/libs`.

**Шаг 4**. Для удобства сборки образа и запуска контейнера вашего приложения напишите `docker-compose.yml`. Контейнер назовите, как вам нравится, а в его конфигурациях пропишите следующее:

- добавьте `build: ./`, который скажет docker-compose, что надо сначала собрать образ для этого контейнера;
- добавьте соответствие порта на хост машине и порта в контейнере для вашего приложения (аналог аргумента `-p` у команды `docker run`).

**Шаг 5.** Два полученных файла добавьте в репозиторий вашего приложения и пришлите ссылку на него.

## Решение

Команды для проверки
```bash
docker build -t hw:latest -t hw:1.0 . --platform linux/amd64

docker run -itd --rm --platform linux/amd64 --name hw -P hw

docker stop hw 

docker-compose up -d
```

Проверка работоспособности
```
GET http://localhost:55000/authorize?password=pass123 HTTP/1.1

HTTP/1.1 400 
Content-Type: application/json
Transfer-Encoding: chunked
Date: Mon, 15 Dec 2025 02:58:26 GMT
Connection: close

{
  "timestamp": "2025-12-15T02:58:25.641Z",
  "status": 400,
  "error": "Bad Request",
  "path": "/authorize"
}



GET http://localhost:55000/authorize?user=aaa&password=123 HTTP/1.1

HTTP/1.1 401 
Content-Type: text/plain;charset=UTF-8
Content-Length: 36
Date: Mon, 15 Dec 2025 03:01:15 GMT
Connection: close

Exception in UnauthorizedUser method



GET http://localhost:55000/authorize?user=admin&password=admin HTTP/1.1

HTTP/1.1 200 
Content-Type: application/json
Transfer-Encoding: chunked
Date: Mon, 15 Dec 2025 03:01:57 GMT
Connection: close

[
  "READ",
  "WRITE",
  "DELETE"
]
```