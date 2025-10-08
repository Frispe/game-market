package com.example.gamecatalogservice.game_catalog.categories.repository;

import com.example.gamecatalogservice.game_catalog.categories.model.CategoryModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<CategoryModel, Long> {
    
    /**
     * Поиск категории по названию
     */
    Optional<CategoryModel> findByName(String name);
    
    /**
     * Поиск категорий по названию (частичное совпадение)
     */
    List<CategoryModel> findByNameContainingIgnoreCase(String name);
}
