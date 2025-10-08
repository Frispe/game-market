package com.example.adminpanelservice.service;

import com.example.adminpanelservice.client.UserServiceClient;
import com.example.adminpanelservice.model.UserModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminUserService {
    
    private static final Logger log = LoggerFactory.getLogger(AdminUserService.class);
    
    @Autowired
    private UserServiceClient userServiceClient;
    
    public List<UserModel> getAllUsers() {
        try {
            log.info("Получение всех пользователей");
            List<UserModel> users = userServiceClient.getAllUsers();
            log.info("Получено {} пользователей", users.size());
            return users;
        } catch (Exception e) {
            log.error("Ошибка при получении пользователей", e);
            return new ArrayList<>();
        }
    }
    
    public UserModel getUserById(Long id) {
        try {
            log.info("Получение пользователя с ID: {}", id);
            return userServiceClient.getUserById(id);
        } catch (Exception e) {
            log.error("Ошибка при получении пользователя с ID: {}", id, e);
            throw new RuntimeException("Не удалось получить пользователя");
        }
    }
    
    public UserModel createUser(UserModel user) {
        try {
            log.info("Создание пользователя: {}", user.getLogin());
            return userServiceClient.createUser(user);
        } catch (Exception e) {
            log.error("Ошибка при создании пользователя: {}", user.getLogin(), e);
            throw new RuntimeException("Не удалось создать пользователя: " + e.getMessage());
        }
    }
    
    public UserModel updateUser(Long id, UserModel user) {
        try {
            log.info("Обновление пользователя с ID: {}", id);
            return userServiceClient.updateUser(id, user);
        } catch (Exception e) {
            log.error("Ошибка при обновлении пользователя с ID: {}", id, e);
            throw new RuntimeException("Не удалось обновить пользователя: " + e.getMessage());
        }
    }
    
    public void deleteUser(Long id) {
        try {
            log.info("Удаление пользователя с ID: {}", id);
            userServiceClient.deleteUser(id);
        } catch (Exception e) {
            log.error("Ошибка при удалении пользователя с ID: {}", id, e);
            throw new RuntimeException("Не удалось удалить пользователя: " + e.getMessage());
        }
    }
}

