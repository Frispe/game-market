package com.example.gamecatalogservice.game_catalog.games.repository;

import com.example.gamecatalogservice.game_catalog.games.model.GamesModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface GamesRepository extends JpaRepository<GamesModel, Long> {
    
    /**
     * Поиск игр по названию (частичное совпадение)
     */
    List<GamesModel> findByTitleContainingIgnoreCase(String title);
    
    /**
     * Поиск игр по разработчику
     */
    List<GamesModel> findByDeveloperId(Long developerId);
    
    /**
     * Поиск игр по стране активации
     */
    List<GamesModel> findByCountryId(Long countryId);
    
    /**
     * Поиск игр по категории
     */
    List<GamesModel> findByCategoryId(Long categoryId);
    
    /**
     * Поиск игр по ценовому диапазону
     */
    List<GamesModel> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
    
    /**
     * Получение всех игр с пагинацией
     */
    Page<GamesModel> findAll(Pageable pageable);
    
    /**
     * Поиск игр по названию с пагинацией
     */
    Page<GamesModel> findByTitleContainingIgnoreCase(String title, Pageable pageable);
}
