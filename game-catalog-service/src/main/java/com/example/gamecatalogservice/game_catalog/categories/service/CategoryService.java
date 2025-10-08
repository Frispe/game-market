package com.example.gamecatalogservice.game_catalog.categories.service;

import com.example.gamecatalogservice.game_catalog.categories.model.CategoryModel;
import com.example.gamecatalogservice.game_catalog.categories.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    /**
     * Создание новой категории
     */
    public CategoryModel createCategory(CategoryModel category) {
        return categoryRepository.save(category);
    }
    
    /**
     * Получение категории по ID
     */
    public Optional<CategoryModel> getCategoryById(Long id) {
        return categoryRepository.findById(id);
    }
    
    /**
     * Получение категории по названию
     */
    public Optional<CategoryModel> getCategoryByName(String name) {
        return categoryRepository.findByName(name);
    }
    
    /**
     * Получение всех категорий
     */
    public List<CategoryModel> getAllCategories() {
        return categoryRepository.findAll();
    }
    
    /**
     * Поиск категорий по названию (частичное совпадение)
     */
    public List<CategoryModel> searchCategoriesByName(String name) {
        return categoryRepository.findByNameContainingIgnoreCase(name);
    }
    
    /**
     * Обновление категории
     */
    public CategoryModel updateCategory(CategoryModel category) {
        return categoryRepository.save(category);
    }
    
    /**
     * Удаление категории по ID
     */
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
    
}
