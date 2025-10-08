package com.example.userservice.user.service;

import com.example.userservice.user.model.UserModel;
import com.example.userservice.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserModel createUser(UserModel user) {
        // Шифруем пароль перед сохранением
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }
    
    /**
     * Получение пользователя по ID
     */
    public Optional<UserModel> getUserById(Long id) {
        return userRepository.findById(id);
    }
    
    /**
     * Получение пользователя по логину
     */
    public Optional<UserModel> getUserByLogin(String login) {
        return userRepository.findByLogin(login);
    }
    
    /**
     * Получение пользователя по email
     */
    public Optional<UserModel> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    /**
     * Получение всех пользователей
     */
    public List<UserModel> getAllUsers() {
        return userRepository.findAll();
    }
    
    /**
     * Обновление пользователя
     */
    public UserModel updateUser(UserModel user) {
        // Если пароль не пустой, шифруем его
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        return userRepository.save(user);
    }
    
    /**
     * Удаление пользователя по ID
     */
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
    
    /**
     * Проверка существования пользователя с указанным логином
     */
    public boolean isLoginExists(String login) {
        return userRepository.findByLogin(login).isPresent();
    }
    
    /**
     * Проверка существования пользователя с указанным email
     */
    public boolean isEmailExists(String email) {
        return userRepository.findByEmail(email).isPresent();
    }
}
