package com.example.apigateway.security;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class GatewayUserDetailsService implements ReactiveUserDetailsService {

    private final WebClient webClient;

    public GatewayUserDetailsService(@LoadBalanced WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder
                .baseUrl("http://user-service")
                .build();
    }

    @Override
    public Mono<UserDetails> findByUsername(String username) {
        System.out.println("Trying to load user: " + username);
        return webClient.get()
                .uri("/api/users/login/{login}", username)
                .retrieve()
                .bodyToMono(Map.class)
                .doOnNext(userData -> System.out.println("User data received: " + userData))
                .map(this::mapToUserDetails)
                .onErrorResume(throwable -> {
                    System.err.println("Error loading user: " + throwable.getMessage());
                    throwable.printStackTrace();
                    return Mono.error(new UsernameNotFoundException("Пользователь не найден: " + username));
                });
    }

    private UserDetails mapToUserDetails(Map<String, Object> userData) {
        String login = (String) userData.get("login");
        String password = (String) userData.get("password");
        String role = (String) userData.get("role");

        System.out.println("Mapping user: " + login + ", role: " + role + ", password length: " + (password != null ? password.length() : "null"));
        System.out.println("User authorities: ROLE_" + role);
        
        // Проверяем, что роль правильно определена
        if (role == null || role.isEmpty()) {
            System.err.println("WARNING: User role is null or empty for user: " + login);
        }

        List<GrantedAuthority> authorities = new ArrayList<>();
        authorities.add(new SimpleGrantedAuthority("ROLE_" + role));

        return new User(login, password, true, true, true, true, authorities);
    }
}
