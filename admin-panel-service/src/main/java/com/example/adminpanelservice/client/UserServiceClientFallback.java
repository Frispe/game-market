package com.example.adminpanelservice.client;

import com.example.adminpanelservice.model.UserModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserServiceClientFallback implements UserServiceClient {
    
    private static final Logger log = LoggerFactory.getLogger(UserServiceClientFallback.class);
    
    @Override
    public List<UserModel> getAllUsers() {
        log.warn("Fallback: user-service недоступен, возвращаем пустой список пользователей");
        return new ArrayList<>();
    }
    
    @Override
    public UserModel getUserById(Long id) {
        log.warn("Fallback: user-service недоступен, не удалось получить пользователя с ID: {}", id);
        throw new RuntimeException("Сервис пользователей недоступен");
    }
    
    @Override
    public UserModel createUser(UserModel user) {
        log.warn("Fallback: user-service недоступен, не удалось создать пользователя: {}", user.getLogin());
        throw new RuntimeException("Сервис пользователей недоступен");
    }
    
    @Override
    public UserModel updateUser(Long id, UserModel user) {
        log.warn("Fallback: user-service недоступен, не удалось обновить пользователя с ID: {}", id);
        throw new RuntimeException("Сервис пользователей недоступен");
    }
    
    @Override
    public void deleteUser(Long id) {
        log.warn("Fallback: user-service недоступен, не удалось удалить пользователя с ID: {}", id);
        throw new RuntimeException("Сервис пользователей недоступен");
    }
}
