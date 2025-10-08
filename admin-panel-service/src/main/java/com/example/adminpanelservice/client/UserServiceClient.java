package com.example.adminpanelservice.client;

import com.example.adminpanelservice.model.UserModel;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "user-service", fallback = UserServiceClientFallback.class)
public interface UserServiceClient {
    
    @GetMapping("/api/users")
    List<UserModel> getAllUsers();
    
    @GetMapping("/api/users/{id}")
    UserModel getUserById(@PathVariable Long id);
    
    @PostMapping("/api/users")
    UserModel createUser(@RequestBody UserModel user);
    
    @PutMapping("/api/users/{id}")
    UserModel updateUser(@PathVariable Long id, @RequestBody UserModel user);
    
    @DeleteMapping("/api/users/{id}")
    void deleteUser(@PathVariable Long id);
}

