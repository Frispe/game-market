package com.example.userservice.user.controller;

import com.example.userservice.user.model.UserModel;
import com.example.userservice.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {
    
    @Autowired
    private UserService userService;
    @PostMapping
    public ResponseEntity<?> createUser(@Valid @RequestBody UserModel user) {
        try {
            // Проверяем, не существует ли уже пользователь с таким логином
            if (userService.isLoginExists(user.getLogin())) {
                return ResponseEntity.badRequest()
                    .body("Пользователь с логином '" + user.getLogin() + "' уже существует");
            }
            
            // Проверяем, не существует ли уже пользователь с таким email
            if (userService.isEmailExists(user.getEmail())) {
                return ResponseEntity.badRequest()
                    .body("Пользователь с email '" + user.getEmail() + "' уже существует");
            }
            
            UserModel createdUser = userService.createUser(user);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при создании пользователя: " + e.getMessage());
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        Optional<UserModel> user = userService.getUserById(id);
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Получение пользователя по логину
     * GET /api/users/login/{login}
     */
    @GetMapping("/login/{login}")
    public ResponseEntity<?> getUserByLogin(@PathVariable String login) {
        Optional<UserModel> user = userService.getUserByLogin(login);
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Получение пользователя по email
     * GET /api/users/email/{email}
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email) {
        Optional<UserModel> user = userService.getUserByEmail(email);
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Получение всех пользователей
     * GET /api/users
     */
    @GetMapping
    public ResponseEntity<List<UserModel>> getAllUsers() {
        List<UserModel> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }
    
    /**
     * Обновление пользователя
     * PUT /api/users/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @Valid @RequestBody UserModel userDetails) {
        try {
            Optional<UserModel> existingUser = userService.getUserById(id);
            if (!existingUser.isPresent()) {
                return ResponseEntity.notFound().build();
            }
            
            UserModel user = existingUser.get();
            user.setName(userDetails.getName());
            user.setSurname(userDetails.getSurname());
            user.setMiddleName(userDetails.getMiddleName());
            user.setLogin(userDetails.getLogin());
            user.setEmail(userDetails.getEmail());
            if (userDetails.getRole() != null) {
                user.setRole(userDetails.getRole());
            }
            
            // Обрабатываем пароль отдельно
            if (userDetails.getPassword() != null && !userDetails.getPassword().isEmpty()) {
                user.setPassword(userDetails.getPassword());
            }
            
            UserModel updatedUser = userService.updateUser(user);
            return ResponseEntity.ok(updatedUser);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при обновлении пользователя: " + e.getMessage());
        }
    }
    
    /**
     * Удаление пользователя
     * DELETE /api/users/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        try {
            Optional<UserModel> user = userService.getUserById(id);
            if (!user.isPresent()) {
                return ResponseEntity.notFound().build();
            }
            
            userService.deleteUser(id);
            return ResponseEntity.ok("Пользователь успешно удален");
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при удалении пользователя: " + e.getMessage());
        }
    }
    
    /**
     * Проверка существования логина
     * GET /api/users/check-login/{login}
     */
    @GetMapping("/check-login/{login}")
    public ResponseEntity<Boolean> checkLoginExists(@PathVariable String login) {
        boolean exists = userService.isLoginExists(login);
        return ResponseEntity.ok(exists);
    }
    
    /**
     * Проверка существования email
     * GET /api/users/check-email/{email}
     */
    @GetMapping("/check-email/{email}")
    public ResponseEntity<Boolean> checkEmailExists(@PathVariable String email) {
        boolean exists = userService.isEmailExists(email);
        return ResponseEntity.ok(exists);
    }
    
    /**
     * Создание администратора (для тестирования)
     * POST /api/users/create-admin
     */
    @PostMapping("/create-admin")
    public ResponseEntity<?> createAdmin(@RequestBody UserModel adminUser) {
        try {
            // Проверяем, не существует ли уже пользователь с таким логином
            if (userService.isLoginExists(adminUser.getLogin())) {
                return ResponseEntity.badRequest()
                    .body("Пользователь с логином '" + adminUser.getLogin() + "' уже существует");
            }
            
            // Проверяем, не существует ли уже пользователь с таким email
            if (userService.isEmailExists(adminUser.getEmail())) {
                return ResponseEntity.badRequest()
                    .body("Пользователь с email '" + adminUser.getEmail() + "' уже существует");
            }
            
            // Устанавливаем роль ADMIN
            adminUser.setRole(com.example.userservice.role.RoleEnum.ADMIN);
            
            UserModel createdAdmin = userService.createUser(adminUser);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdAdmin);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при создании администратора: " + e.getMessage());
        }
    }
}
