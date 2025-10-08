package com.example.gamecatalogservice.game_catalog.developers.repository;

import com.example.gamecatalogservice.game_catalog.developers.model.DeveloperModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeveloperRepository extends JpaRepository<DeveloperModel, Long> {
    
    /**
     * Поиск разработчика по названию
     */
    Optional<DeveloperModel> findByName(String name);
    
    /**
     * Поиск разработчиков по стране
     */
    List<DeveloperModel> findByCountry(String country);
    
    /**
     * Поиск разработчиков по названию (частичное совпадение)
     */
    List<DeveloperModel> findByNameContainingIgnoreCase(String name);
}
