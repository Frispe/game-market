package com.example.adminpanelservice.service;

import com.example.adminpanelservice.client.GameServiceClient;
import com.example.adminpanelservice.model.DeveloperModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminDeveloperService {
    
    private static final Logger log = LoggerFactory.getLogger(AdminDeveloperService.class);
    
    @Autowired
    private GameServiceClient gameServiceClient;
    
    public List<DeveloperModel> getAllDevelopers() {
        try {
            log.info("Получение всех разработчиков");
            return gameServiceClient.getAllDevelopers();
        } catch (Exception e) {
            log.error("Ошибка при получении разработчиков", e);
            return new ArrayList<>();
        }
    }
    
    public DeveloperModel getDeveloperById(Long id) {
        try {
            log.info("Получение разработчика с ID: {}", id);
            return gameServiceClient.getDeveloperById(id);
        } catch (Exception e) {
            log.error("Ошибка при получении разработчика с ID: {}", id, e);
            throw new RuntimeException("Не удалось получить разработчика");
        }
    }
    
    public DeveloperModel createDeveloper(DeveloperModel developer) {
        try {
            log.info("Создание разработчика: {}", developer.getName());
            return gameServiceClient.createDeveloper(developer);
        } catch (Exception e) {
            log.error("Ошибка при создании разработчика: {}", developer.getName(), e);
            throw new RuntimeException("Не удалось создать разработчика: " + e.getMessage());
        }
    }
    
    public DeveloperModel updateDeveloper(Long id, DeveloperModel developer) {
        try {
            log.info("Обновление разработчика с ID: {}", id);
            return gameServiceClient.updateDeveloper(id, developer);
        } catch (Exception e) {
            log.error("Ошибка при обновлении разработчика с ID: {}", id, e);
            throw new RuntimeException("Не удалось обновить разработчика: " + e.getMessage());
        }
    }
    
    public void deleteDeveloper(Long id) {
        try {
            log.info("Удаление разработчика с ID: {}", id);
            gameServiceClient.deleteDeveloper(id);
        } catch (Exception e) {
            log.error("Ошибка при удалении разработчика с ID: {}", id, e);
            throw new RuntimeException("Не удалось удалить разработчика: " + e.getMessage());
        }
    }
}
