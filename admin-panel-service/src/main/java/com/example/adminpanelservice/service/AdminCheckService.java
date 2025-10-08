package com.example.adminpanelservice.service;


import com.example.adminpanelservice.client.OrderServiceClient;
import com.example.adminpanelservice.model.CheckModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminCheckService {
    
    private static final Logger log = LoggerFactory.getLogger(AdminCheckService.class);
    
    @Autowired
    private OrderServiceClient orderServiceClient;
    
    public List<CheckModel> getAllChecks() {
        try {
            log.info("Получение всех чеков");
            return orderServiceClient.getAllChecks();
        } catch (Exception e) {
            log.error("Ошибка при получении чеков", e);
            return new ArrayList<>();
        }
    }
    
    public CheckModel getCheckById(Long id) {
        try {
            log.info("Получение чека с ID: {}", id);
            return orderServiceClient.getCheckById(id);
        } catch (Exception e) {
            log.error("Ошибка при получении чека с ID: {}", id, e);
            throw new RuntimeException("Не удалось получить чек");
        }
    }
    
    public CheckModel createCheck(CheckModel check) {
        try {
            log.info("Создание чека для заказа: {}", check.getOrder() != null ? check.getOrder().getId() : "не указан");
            return orderServiceClient.createCheck(check);
        } catch (Exception e) {
            log.error("Ошибка при создании чека", e);
            throw new RuntimeException("Не удалось создать чек: " + e.getMessage());
        }
    }
    
    public CheckModel updateCheck(Long id, CheckModel check) {
        try {
            log.info("Обновление чека с ID: {}", id);
            return orderServiceClient.updateCheck(id, check);
        } catch (Exception e) {
            log.error("Ошибка при обновлении чека с ID: {}", id, e);
            throw new RuntimeException("Не удалось обновить чек: " + e.getMessage());
        }
    }
    
    public void deleteCheck(Long id) {
        try {
            log.info("Удаление чека с ID: {}", id);
            orderServiceClient.deleteCheck(id);
        } catch (Exception e) {
            log.error("Ошибка при удалении чека с ID: {}", id, e);
            throw new RuntimeException("Не удалось удалить чек: " + e.getMessage());
        }
    }
}
