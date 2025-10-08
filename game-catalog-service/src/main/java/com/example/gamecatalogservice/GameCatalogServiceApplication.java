package com.example.gamecatalogservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableDiscoveryClient
@EnableJpaRepositories
public class GameCatalogServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(GameCatalogServiceApplication.class, args);
    }

}
