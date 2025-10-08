package com.example.adminpanelservice.service;

import com.example.adminpanelservice.client.GameServiceClient;
import com.example.adminpanelservice.model.RequirementModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminRequirementService {
    
    private static final Logger log = LoggerFactory.getLogger(AdminRequirementService.class);
    
    @Autowired
    private GameServiceClient gameServiceClient;
    
    public List<RequirementModel> getAllRequirements() {
        try {
            log.info("Получение всех системных требований");
            return gameServiceClient.getAllRequirements();
        } catch (Exception e) {
            log.error("Ошибка при получении системных требований", e);
            return new ArrayList<>();
        }
    }
    
    public RequirementModel getRequirementById(Long id) {
        try {
            log.info("Получение системных требований с ID: {}", id);
            return gameServiceClient.getRequirementById(id);
        } catch (Exception e) {
            log.error("Ошибка при получении системных требований с ID: {}", id, e);
            throw new RuntimeException("Не удалось получить системные требования");
        }
    }
    
    public RequirementModel createRequirement(RequirementModel requirement) {
        try {
            log.info("Создание системных требований для ОС: {}", requirement.getOperatingSystem());
            return gameServiceClient.createRequirement(requirement);
        } catch (Exception e) {
            log.error("Ошибка при создании системных требований", e);
            throw new RuntimeException("Не удалось создать системные требования: " + e.getMessage());
        }
    }
    
    public RequirementModel updateRequirement(Long id, RequirementModel requirement) {
        try {
            log.info("Обновление системных требований с ID: {}", id);
            return gameServiceClient.updateRequirement(id, requirement);
        } catch (Exception e) {
            log.error("Ошибка при обновлении системных требований с ID: {}", id, e);
            throw new RuntimeException("Не удалось обновить системные требования: " + e.getMessage());
        }
    }
    
    public void deleteRequirement(Long id) {
        try {
            log.info("Удаление системных требований с ID: {}", id);
            gameServiceClient.deleteRequirement(id);
        } catch (Exception e) {
            log.error("Ошибка при удалении системных требований с ID: {}", id, e);
            throw new RuntimeException("Не удалось удалить системные требования: " + e.getMessage());
        }
    }
}
