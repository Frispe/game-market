# Инструкции по запуску

## Шаг 1: Установка необходимого ПО

### Java
- Скачайте и установите Java 17 или выше
- Проверьте установку: `java -version`

### Maven
- Скачайте и установите Maven 3.6 или выше
- Проверьте установку: `mvn -version`

### PostgreSQL
- Скачайте и установите PostgreSQL 15 или выше
- Запустите PostgreSQL сервис

## Шаг 2: Настройка базы данных

Откройте PostgreSQL и выполните следующие команды:

```sql
-- Создание баз данных
CREATE DATABASE w9_user_db;
CREATE DATABASE w9_games_db;
CREATE DATABASE w9_orders_db;

-- Проверка создания
\l
```

## Шаг 3: Настройка конфигурации

Убедитесь, что в файлах конфигурации указаны правильные настройки базы данных:

- `config-repo/user-service.properties`
- `config-repo/game-catalog-service.properties`
- `config-repo/order-service.properties`

Проверьте настройки подключения к PostgreSQL:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5433/w9_user_db
spring.datasource.username=postgres
spring.datasource.password=qwerty
```

## Шаг 4: Запуск сервисов

Откройте 7 терминалов и запустите сервисы в следующем порядке:

### Терминал 1 - Eureka Server
```bash
cd eureka_server
mvn spring-boot:run
```
Дождитесь сообщения "Started EurekaServerApplication"

### Терминал 2 - Config Server
```bash
cd config-server
mvn spring-boot:run
```
Дождитесь сообщения "Started ConfigServerApplication"

### Терминал 3 - API Gateway
```bash
cd api-gateway
mvn spring-boot:run
```
Дождитесь сообщения "Started ApiGatewayApplication"

### Терминал 4 - User Service
```bash
cd user-service
mvn spring-boot:run
```
Дождитесь сообщения "Started UserServiceApplication"

### Терминал 5 - Game Catalog Service
```bash
cd game-catalog-service
mvn spring-boot:run
```
Дождитесь сообщения "Started GameCatalogServiceApplication"

### Терминал 6 - Order Service
```bash
cd order-service
mvn spring-boot:run
```
Дождитесь сообщения "Started OrderServiceApplication"

### Терминал 7 - Admin Panel Service
```bash
cd admin-panel-service
mvn spring-boot:run
```
Дождитесь сообщения "Started AdminPanelServiceApplication"

## Шаг 5: Проверка запуска

### Проверка Eureka
Откройте браузер и перейдите на: http://localhost:8761
Должны быть видны все зарегистрированные сервисы.

### Проверка главной страницы
Откройте браузер и перейдите на: http://localhost:8080
Должна открыться главная страница Game Market.

### Проверка админ панели
Откройте браузер и перейдите на: http://localhost:8080/admin/dashboard
Должна открыться административная панель.

## Возможные проблемы

### Проблема: Сервис не запускается
**Решение**: Проверьте, что предыдущие сервисы запущены и работают.

### Проблема: Ошибка подключения к базе данных
**Решение**: Убедитесь, что PostgreSQL запущен и базы данных созданы.

### Проблема: Порт занят
**Решение**: Остановите процесс, использующий порт, или измените порт в конфигурации.

### Проблема: Сервис не регистрируется в Eureka
**Решение**: Проверьте, что Eureka Server запущен и доступен.

## Остановка сервисов

Для остановки всех сервисов нажмите `Ctrl+C` в каждом терминале.
