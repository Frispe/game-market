package com.example.adminpanelservice.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {
    
    @GetMapping("/")
    public String home() {
        return "redirect:/admin/dashboard";
    }
    
    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
