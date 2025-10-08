package com.example.gamecatalogservice.game_catalog.games.service;

import com.example.gamecatalogservice.game_catalog.games.model.GamesModel;
import com.example.gamecatalogservice.game_catalog.games.repository.GamesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class GamesService {
    
    @Autowired
    private GamesRepository gamesRepository;
    
    /**
     * Создание новой игры
     */
    public GamesModel createGame(GamesModel game) {
        return gamesRepository.save(game);
    }
    
    /**
     * Получение игры по ID
     */
    public Optional<GamesModel> getGameById(Long id) {
        return gamesRepository.findById(id);
    }
    
    /**
     * Получение всех игр
     */
    public List<GamesModel> getAllGames() {
        return gamesRepository.findAll();
    }
    
    /**
     * Получение всех игр с пагинацией
     */
    public Page<GamesModel> getAllGames(Pageable pageable) {
        return gamesRepository.findAll(pageable);
    }
    
    /**
     * Поиск игр по названию (частичное совпадение)
     */
    public List<GamesModel> searchGamesByTitle(String title) {
        return gamesRepository.findByTitleContainingIgnoreCase(title);
    }
    
    /**
     * Поиск игр по названию с пагинацией
     */
    public Page<GamesModel> searchGames(String title, Pageable pageable) {
        return gamesRepository.findByTitleContainingIgnoreCase(title, pageable);
    }
    
    /**
     * Поиск игр по разработчику
     */
    public List<GamesModel> getGamesByDeveloper(Long developerId) {
        return gamesRepository.findByDeveloperId(developerId);
    }
    
    /**
     * Поиск игр по стране активации
     */
    public List<GamesModel> getGamesByCountry(Long countryId) {
        return gamesRepository.findByCountryId(countryId);
    }
    
    /**
     * Поиск игр по категории
     */
    public List<GamesModel> getGamesByCategory(Long categoryId) {
        return gamesRepository.findByCategoryId(categoryId);
    }
    
    /**
     * Поиск игр по ценовому диапазону
     */
    public List<GamesModel> getGamesByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return gamesRepository.findByPriceBetween(minPrice, maxPrice);
    }
    
    
    
    /**
     * Обновление игры
     */
    public GamesModel updateGame(GamesModel game) {
        return gamesRepository.save(game);
    }
    
    /**
     * Удаление игры по ID
     */
    public void deleteGame(Long id) {
        gamesRepository.deleteById(id);
    }
}
