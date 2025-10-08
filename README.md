# Game Market

Микросервисная система для продажи цифровых игр.

## Описание

Game Market - это веб-приложение для продажи цифровых игр, построенное на микросервисной архитектуре. Система состоит из нескольких сервисов, каждый из которых отвечает за свою область функциональности.

## Технологии

- Java 17
- Spring Boot 3.2.5
- Spring Cloud 2023.0.1
- PostgreSQL
- Maven
- Thymeleaf
- Bootstrap

## Структура проекта

```
game-market/
├── eureka_server/           # Service Discovery (порт 8761)
├── config-server/           # Централизованная конфигурация (порт 8888)
├── api-gateway/             # API Gateway (порт 8080)
├── user-service/            # Управление пользователями (порт 8082)
├── game-catalog-service/    # Каталог игр и фронтенд (порт 8081)
├── order-service/           # Управление заказами (порт 8083)
├── admin-panel-service/     # Административная панель (порт 8084)
└── config-repo/             # Конфигурационные файлы
```

## Предварительные требования

- Java 17 или выше
- Maven 3.6 или выше
- PostgreSQL 15 или выше

## Настройка базы данных

Создайте три базы данных в PostgreSQL:

```sql
CREATE DATABASE w9_user_db;
CREATE DATABASE w9_games_db;
CREATE DATABASE w9_orders_db;
```

## Запуск проекта

Сервисы нужно запускать в определенном порядке:

### 1. Eureka Server
```bash
cd eureka_server
mvn spring-boot:run
```

### 2. Config Server
```bash
cd config-server
mvn spring-boot:run
```

### 3. API Gateway
```bash
cd api-gateway
mvn spring-boot:run
```

### 4. User Service
```bash
cd user-service
mvn spring-boot:run
```

### 5. Game Catalog Service
```bash
cd game-catalog-service
mvn spring-boot:run
```

### 6. Order Service
```bash
cd order-service
mvn spring-boot:run
```

### 7. Admin Panel Service
```bash
cd admin-panel-service
mvn spring-boot:run
```

## Доступ к приложению

- Главная страница: http://localhost:8080
- Админ панель: http://localhost:8080/admin/dashboard
- Eureka Dashboard: http://localhost:8761

## Функциональность

### Для пользователей
- Просмотр каталога игр
- Поиск игр по названию
- Регистрация и авторизация
- Создание заказов

### Для администраторов
- Управление пользователями
- Управление играми
- Управление заказами
- Управление категориями и разработчиками

## Система ролей

- **USER** - обычный пользователь
- **MODERATOR** - модератор
- **ADMIN** - администратор

## Автор

Студент группы П-6-23
