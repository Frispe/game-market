# 🔐 Система аутентификации и авторизации

## 📋 Роли пользователей

### 1. **USER** (Пользователь)
- **Доступ**: Только к собственным данным
- **Права**: 
  - Просмотр собственного профиля
  - Редактирование собственного профиля
  - Создание заказов
  - Просмотр каталога игр

### 2. **MODERATOR** (Модератор)
- **Доступ**: Ко всем таблицам кроме пользователей
- **Права**:
  - Все права USER
  - Управление играми (CRUD)
  - Управление заказами (CRUD)
  - Просмотр всех пользователей (только чтение)
  - Редактирование пользователей

### 3. **ADMIN** (Администратор)
- **Доступ**: Ко всем таблицам и функциям
- **Права**:
  - Все права MODERATOR
  - Полное управление пользователями (CRUD)
  - Изменение ролей пользователей
  - Доступ к административной панели

## 🚀 API Эндпоинты

### Аутентификация
```
POST /api/auth/login
POST /api/auth/register
POST /api/auth/validate
```

### Управление пользователями
```
GET    /api/users           - Получить всех пользователей (ADMIN)
GET    /api/users/{id}      - Получить пользователя по ID
POST   /api/users           - Создать пользователя (открыто)
PUT    /api/users/{id}      - Обновить пользователя (ADMIN, MODERATOR)
DELETE /api/users/{id}      - Удалить пользователя (ADMIN)
```

### Управление ролями
```
PUT /api/roles/{userId}/change?newRole=ADMIN  - Изменить роль (ADMIN)
GET /api/roles/users/{role}                   - Получить пользователей по роли (ADMIN, MODERATOR)
GET /api/roles/available                      - Получить доступные роли
```

## 🔑 Использование JWT токенов

### Заголовок авторизации
```
Authorization: Bearer <jwt_token>
```

### Пример запроса
```bash
curl -H "Authorization: Bearer eyJhbGciOiJIUzI1NiJ9..." \
     http://localhost:8082/api/users
```

## 📝 Примеры использования

### 1. Регистрация пользователя
```bash
curl -X POST http://localhost:8082/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Иван",
    "surname": "Иванов",
    "login": "ivan123",
    "password": "password123",
    "email": "ivan@example.com"
  }'
```

### 2. Вход в систему
```bash
curl -X POST http://localhost:8082/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "login": "ivan123",
    "password": "password123"
  }'
```

### 3. Получение всех пользователей (только для ADMIN)
```bash
curl -H "Authorization: Bearer <token>" \
     http://localhost:8082/api/users
```

### 4. Изменение роли пользователя (только для ADMIN)
```bash
curl -X PUT "http://localhost:8082/api/roles/1/change?newRole=MODERATOR" \
  -H "Authorization: Bearer <admin_token>"
```

## ⚙️ Конфигурация

### JWT настройки (application.properties)
```properties
jwt.secret=mySecretKeyForJWTTokenGeneration123456789
jwt.expiration=86400000  # 24 часа в миллисекундах
```

### Spring Security
- CSRF отключен
- Stateless сессии
- JWT фильтр для проверки токенов
- AOP для проверки ролей

## 🛡️ Безопасность

1. **Пароли** автоматически шифруются с помощью BCrypt
2. **JWT токены** подписываются секретным ключом
3. **Роли** проверяются на уровне методов через AOP
4. **Пароли** никогда не возвращаются в API ответах

## 🔧 Интеграция с другими сервисами

Для использования в других микросервисах:

1. Добавьте зависимость на JWT библиотеку
2. Используйте `JwtTokenValidator` для проверки токенов
3. Извлекайте роль из токена для проверки прав доступа

```java
@Autowired
private JwtTokenValidator jwtValidator;

public boolean hasRole(String token, String requiredRole) {
    if (!jwtValidator.validateToken(token)) {
        return false;
    }
    String userRole = jwtValidator.getRoleFromToken(token);
    return requiredRole.equals(userRole);
}
```

