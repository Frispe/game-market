package com.example.userservice.user.repository;

import com.example.userservice.user.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserModel, Long> {
    
    /**
     * Поиск пользователя по логину
     */
    Optional<UserModel> findByLogin(String login);
    
    /**
     * Поиск пользователя по email
     */
    Optional<UserModel> findByEmail(String email);
}
