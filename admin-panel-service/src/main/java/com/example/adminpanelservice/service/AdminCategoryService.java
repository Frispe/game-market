package com.example.adminpanelservice.service;

import com.example.adminpanelservice.client.GameServiceClient;
import com.example.adminpanelservice.model.CategoryModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminCategoryService {
    
    private static final Logger log = LoggerFactory.getLogger(AdminCategoryService.class);
    
    @Autowired
    private GameServiceClient gameServiceClient;
    
    public List<CategoryModel> getAllCategories() {
        try {
            log.info("Получение всех категорий");
            return gameServiceClient.getAllCategories();
        } catch (Exception e) {
            log.error("Ошибка при получении категорий", e);
            return new ArrayList<>();
        }
    }
    
    public CategoryModel getCategoryById(Long id) {
        try {
            log.info("Получение категории с ID: {}", id);
            return gameServiceClient.getCategoryById(id);
        } catch (Exception e) {
            log.error("Ошибка при получении категории с ID: {}", id, e);
            throw new RuntimeException("Не удалось получить категорию");
        }
    }
    
    public CategoryModel createCategory(CategoryModel category) {
        try {
            log.info("Создание категории: {}", category.getName());
            return gameServiceClient.createCategory(category);
        } catch (Exception e) {
            log.error("Ошибка при создании категории: {}", category.getName(), e);
            throw new RuntimeException("Не удалось создать категорию: " + e.getMessage());
        }
    }
    
    public CategoryModel updateCategory(Long id, CategoryModel category) {
        try {
            log.info("Обновление категории с ID: {}", id);
            return gameServiceClient.updateCategory(id, category);
        } catch (Exception e) {
            log.error("Ошибка при обновлении категории с ID: {}", id, e);
            throw new RuntimeException("Не удалось обновить категорию: " + e.getMessage());
        }
    }
    
    public void deleteCategory(Long id) {
        try {
            log.info("Удаление категории с ID: {}", id);
            gameServiceClient.deleteCategory(id);
        } catch (Exception e) {
            log.error("Ошибка при удалении категории с ID: {}", id, e);
            throw new RuntimeException("Не удалось удалить категорию: " + e.getMessage());
        }
    }
}
