package com.example.gamecatalogservice.game_catalog.countries.repository;

import com.example.gamecatalogservice.game_catalog.countries.model.CountryModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CountryRepository extends JpaRepository<CountryModel, Long> {
    
    /**
     * Поиск страны по названию
     */
    Optional<CountryModel> findByName(String name);
    
    /**
     * Поиск стран по названию (частичное совпадение)
     */
    List<CountryModel> findByNameContainingIgnoreCase(String name);
}
