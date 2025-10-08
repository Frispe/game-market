package com.example.gamecatalogservice.game_catalog.categories.controller;

import com.example.gamecatalogservice.game_catalog.categories.model.CategoryModel;
import com.example.gamecatalogservice.game_catalog.categories.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*")
public class CategoryController {
    
    @Autowired
    private CategoryService categoryService;
    
    /**
     * Создание новой категории
     * POST /api/categories
     */
    @PostMapping
    public ResponseEntity<?> createCategory(@Valid @RequestBody CategoryModel category) {
        try {
            CategoryModel createdCategory = categoryService.createCategory(category);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdCategory);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при создании категории: " + e.getMessage());
        }
    }
    
    /**
     * Получение категории по ID
     * GET /api/categories/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id) {
        Optional<CategoryModel> category = categoryService.getCategoryById(id);
        if (category.isPresent()) {
            return ResponseEntity.ok(category.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Получение категории по названию
     * GET /api/categories/name/{name}
     */
    @GetMapping("/name/{name}")
    public ResponseEntity<?> getCategoryByName(@PathVariable String name) {
        Optional<CategoryModel> category = categoryService.getCategoryByName(name);
        if (category.isPresent()) {
            return ResponseEntity.ok(category.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Получение всех категорий
     * GET /api/categories
     */
    @GetMapping
    public ResponseEntity<List<CategoryModel>> getAllCategories() {
        List<CategoryModel> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(categories);
    }
    
    /**
     * Поиск категорий по названию (частичное совпадение)
     * GET /api/categories/search/{name}
     */
    @GetMapping("/search/{name}")
    public ResponseEntity<List<CategoryModel>> searchCategoriesByName(@PathVariable String name) {
        List<CategoryModel> categories = categoryService.searchCategoriesByName(name);
        return ResponseEntity.ok(categories);
    }
    
    /**
     * Обновление категории
     * PUT /api/categories/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable Long id, @Valid @RequestBody CategoryModel categoryDetails) {
        try {
            Optional<CategoryModel> existingCategory = categoryService.getCategoryById(id);
            if (!existingCategory.isPresent()) {
                return ResponseEntity.notFound().build();
            }
            
            CategoryModel category = existingCategory.get();
            category.setName(categoryDetails.getName());
            
            CategoryModel updatedCategory = categoryService.updateCategory(category);
            return ResponseEntity.ok(updatedCategory);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при обновлении категории: " + e.getMessage());
        }
    }
    
    /**
     * Удаление категории
     * DELETE /api/categories/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long id) {
        try {
            Optional<CategoryModel> category = categoryService.getCategoryById(id);
            if (!category.isPresent()) {
                return ResponseEntity.notFound().build();
            }
            
            categoryService.deleteCategory(id);
            return ResponseEntity.ok("Категория успешно удалена");
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при удалении категории: " + e.getMessage());
        }
    }
    
}
