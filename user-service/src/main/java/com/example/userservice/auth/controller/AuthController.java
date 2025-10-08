package com.example.userservice.auth.controller;

import com.example.userservice.auth.dto.RegisterRequest;
import com.example.userservice.role.RoleEnum;
import com.example.userservice.user.model.UserModel;
import com.example.userservice.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String loginPage(@RequestParam(value = "error", required = false) String error,
                           @RequestParam(value = "logout", required = false) String logout,
                           Model model) {
        if (error != null) {
            model.addAttribute("error", "Неверный логин или пароль");
        }
        if (logout != null) {
            model.addAttribute("message", "Вы успешно вышли из системы");
        }
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("registerRequest", new RegisterRequest());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid RegisterRequest registerRequest, 
                          BindingResult bindingResult, 
                          Model model) {
        
        if (bindingResult.hasErrors()) {
            return "register";
        }

        // Проверяем, существует ли пользователь с таким логином
        if (userService.isLoginExists(registerRequest.getLogin())) {
            model.addAttribute("error", "Пользователь с таким логином уже существует");
            return "register";
        }

        // Проверяем, существует ли пользователь с таким email
        if (userService.isEmailExists(registerRequest.getEmail())) {
            model.addAttribute("error", "Пользователь с таким email уже существует");
            return "register";
        }

        // Создаем нового пользователя
        UserModel newUser = new UserModel(
                registerRequest.getName(),
                registerRequest.getSurname(),
                registerRequest.getMiddleName(),
                registerRequest.getLogin(),
                passwordEncoder.encode(registerRequest.getPassword()),
                registerRequest.getEmail(),
                RoleEnum.USER
        );

        userService.createUser(newUser);
        model.addAttribute("success", "Регистрация прошла успешно! Теперь вы можете войти в систему.");
        return "login";
    }
}
