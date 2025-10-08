package com.example.adminpanelservice.service;

import com.example.adminpanelservice.client.GameServiceClient;
import com.example.adminpanelservice.model.GamesModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminGameService {
    
    private static final Logger log = LoggerFactory.getLogger(AdminGameService.class);
    
    @Autowired
    private GameServiceClient gameServiceClient;
    
    public List<GamesModel> getAllGames() {
        try {
            log.info("Получение всех игр");
            return gameServiceClient.getAllGames();
        } catch (Exception e) {
            log.error("Ошибка при получении игр", e);
            return new ArrayList<>();
        }
    }
    
    public GamesModel getGameById(Long id) {
        try {
            log.info("Получение игры с ID: {}", id);
            return gameServiceClient.getGameById(id);
        } catch (Exception e) {
            log.error("Ошибка при получении игры с ID: {}", id, e);
            throw new RuntimeException("Не удалось получить игру");
        }
    }
    
    public GamesModel createGame(GamesModel game) {
        try {
            log.info("Создание игры: {}", game.getTitle());
            return gameServiceClient.createGame(game);
        } catch (Exception e) {
            log.error("Ошибка при создании игры: {}", game.getTitle(), e);
            throw new RuntimeException("Не удалось создать игру: " + e.getMessage());
        }
    }
    
    public GamesModel updateGame(Long id, GamesModel game) {
        try {
            log.info("Обновление игры с ID: {}", id);
            return gameServiceClient.updateGame(id, game);
        } catch (Exception e) {
            log.error("Ошибка при обновлении игры с ID: {}", id, e);
            throw new RuntimeException("Не удалось обновить игру: " + e.getMessage());
        }
    }
    
    public void deleteGame(Long id) {
        try {
            log.info("Удаление игры с ID: {}", id);
            gameServiceClient.deleteGame(id);
        } catch (Exception e) {
            log.error("Ошибка при удалении игры с ID: {}", id, e);
            throw new RuntimeException("Не удалось удалить игру: " + e.getMessage());
        }
    }
}

