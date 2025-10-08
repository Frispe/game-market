# API Документация

## User Service API (порт 8082)

### Получить всех пользователей
- **URL**: `/api/users`
- **Метод**: GET
- **Описание**: Возвращает список всех пользователей
- **Ответ**: 
```json
[
  {
    "id": 1,
    "name": "Иван",
    "surname": "Иванов",
    "middleName": "Петрович",
    "login": "ivan123",
    "email": "ivan@example.com",
    "role": "USER"
  }
]
```

### Получить пользователя по ID
- **URL**: `/api/users/{id}`
- **Метод**: GET
- **Параметры**: id - ID пользователя
- **Ответ**: 
```json
{
  "id": 1,
  "name": "Иван",
  "surname": "Иванов",
  "login": "ivan123",
  "email": "ivan@example.com",
  "role": "USER"
}
```

### Создать пользователя
- **URL**: `/api/users`
- **Метод**: POST
- **Тело запроса**:
```json
{
  "name": "Петр",
  "surname": "Петров",
  "middleName": "Сергеевич",
  "login": "petr123",
  "password": "password123",
  "email": "petr@example.com"
}
```
- **Ответ**: 201 Created + данные созданного пользователя

### Обновить пользователя
- **URL**: `/api/users/{id}`
- **Метод**: PUT
- **Параметры**: id - ID пользователя
- **Тело запроса**: JSON с обновляемыми полями
- **Ответ**: 200 OK + обновленные данные пользователя

### Удалить пользователя
- **URL**: `/api/users/{id}`
- **Метод**: DELETE
- **Параметры**: id - ID пользователя
- **Ответ**: 200 OK

### Проверить существование логина
- **URL**: `/api/users/check-login/{login}`
- **Метод**: GET
- **Параметры**: login - логин для проверки
- **Ответ**: true/false

### Проверить существование email
- **URL**: `/api/users/check-email/{email}`
- **Метод**: GET
- **Параметры**: email - email для проверки
- **Ответ**: true/false

## Game Catalog Service API (порт 8081)

### Получить все игры
- **URL**: `/api/games`
- **Метод**: GET
- **Описание**: Возвращает список всех игр
- **Ответ**:
```json
[
  {
    "id": 1,
    "title": "Cyberpunk 2077",
    "description": "Игра в жанре RPG",
    "price": 1999.99,
    "developer": {
      "id": 1,
      "name": "CD Projekt RED"
    },
    "category": {
      "id": 1,
      "name": "RPG"
    },
    "imageUrl": "/images/cyberpunk.jpg"
  }
]
```

### Получить игру по ID
- **URL**: `/api/games/{id}`
- **Метод**: GET
- **Параметры**: id - ID игры
- **Ответ**: JSON с данными игры

### Создать игру
- **URL**: `/api/games`
- **Метод**: POST
- **Тело запроса**:
```json
{
  "title": "Новая игра",
  "description": "Описание игры",
  "price": 999.99,
  "developer": {
    "id": 1
  },
  "category": {
    "id": 1
  },
  "country": {
    "id": 1
  }
}
```

### Поиск игр по названию
- **URL**: `/api/games/search/title/{title}`
- **Метод**: GET
- **Параметры**: title - название для поиска
- **Ответ**: Список найденных игр

### Получить все категории
- **URL**: `/api/categories`
- **Метод**: GET
- **Ответ**:
```json
[
  {
    "id": 1,
    "name": "RPG"
  },
  {
    "id": 2,
    "name": "Action"
  }
]
```

### Получить всех разработчиков
- **URL**: `/api/developers`
- **Метод**: GET
- **Ответ**:
```json
[
  {
    "id": 1,
    "name": "CD Projekt RED",
    "country": "Польша"
  }
]
```

### Получить все страны
- **URL**: `/api/countries`
- **Метод**: GET
- **Ответ**:
```json
[
  {
    "id": 1,
    "name": "Россия"
  }
]
```

## Order Service API (порт 8083)

### Получить все заказы
- **URL**: `/api/orders`
- **Метод**: GET
- **Ответ**:
```json
[
  {
    "id": 1,
    "orderNumber": "ORD-001",
    "userId": 1,
    "gameId": 1,
    "totalAmount": 1999.99,
    "status": "PENDING",
    "createdAt": "2024-01-01T10:00:00"
  }
]
```

### Получить заказ по ID
- **URL**: `/api/orders/{id}`
- **Метод**: GET
- **Параметры**: id - ID заказа
- **Ответ**: JSON с данными заказа

### Получить заказ по номеру
- **URL**: `/api/orders/number/{orderNumber}`
- **Метод**: GET
- **Параметры**: orderNumber - номер заказа
- **Ответ**: JSON с данными заказа

### Создать заказ
- **URL**: `/api/orders`
- **Метод**: POST
- **Тело запроса**:
```json
{
  "orderNumber": "ORD-002",
  "userId": 1,
  "gameId": 1,
  "totalAmount": 1999.99,
  "paymentMethod": {
    "id": 1
  }
}
```

### Обновить заказ
- **URL**: `/api/orders/{id}`
- **Метод**: PUT
- **Параметры**: id - ID заказа
- **Тело запроса**: JSON с обновляемыми полями

### Обновить статус заказа
- **URL**: `/api/orders/{id}/status`
- **Метод**: PATCH
- **Параметры**: 
  - id - ID заказа
  - status - новый статус (PENDING, PAID, CANCELLED, COMPLETED)

### Получить заказы пользователя
- **URL**: `/api/orders/user/{userId}`
- **Метод**: GET
- **Параметры**: userId - ID пользователя
- **Ответ**: Список заказов пользователя

### Получить все способы оплаты
- **URL**: `/api/payment-methods`
- **Метод**: GET
- **Ответ**:
```json
[
  {
    "id": 1,
    "name": "Банковская карта"
  },
  {
    "id": 2,
    "name": "Электронные деньги"
  }
]
```

## Коды ответов

- **200 OK** - Успешный запрос
- **201 Created** - Ресурс создан
- **400 Bad Request** - Неверный запрос
- **404 Not Found** - Ресурс не найден
- **500 Internal Server Error** - Внутренняя ошибка сервера

## Примеры использования

### Создание пользователя через curl
```bash
curl -X POST http://localhost:8082/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Тест",
    "surname": "Пользователь",
    "login": "testuser",
    "password": "password123",
    "email": "test@example.com"
  }'
```

### Получение всех игр
```bash
curl http://localhost:8081/api/games
```

### Создание заказа
```bash
curl -X POST http://localhost:8083/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "orderNumber": "ORD-003",
    "userId": 1,
    "gameId": 1,
    "totalAmount": 1999.99,
    "paymentMethod": {
      "id": 1
    }
  }'
```
