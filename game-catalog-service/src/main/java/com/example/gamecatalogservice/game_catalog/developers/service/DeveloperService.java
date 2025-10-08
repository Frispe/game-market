package com.example.gamecatalogservice.game_catalog.developers.service;

import com.example.gamecatalogservice.game_catalog.developers.model.DeveloperModel;
import com.example.gamecatalogservice.game_catalog.developers.repository.DeveloperRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DeveloperService {
    
    @Autowired
    private DeveloperRepository developerRepository;
    
    /**
     * Создание нового разработчика
     */
    public DeveloperModel createDeveloper(DeveloperModel developer) {
        return developerRepository.save(developer);
    }
    
    /**
     * Получение разработчика по ID
     */
    public Optional<DeveloperModel> getDeveloperById(Long id) {
        return developerRepository.findById(id);
    }
    
    /**
     * Получение разработчика по названию
     */
    public Optional<DeveloperModel> getDeveloperByName(String name) {
        return developerRepository.findByName(name);
    }
    
    /**
     * Получение всех разработчиков
     */
    public List<DeveloperModel> getAllDevelopers() {
        return developerRepository.findAll();
    }
    
    /**
     * Получение разработчиков по стране
     */
    public List<DeveloperModel> getDevelopersByCountry(String country) {
        return developerRepository.findByCountry(country);
    }
    
    /**
     * Поиск разработчиков по названию (частичное совпадение)
     */
    public List<DeveloperModel> searchDevelopersByName(String name) {
        return developerRepository.findByNameContainingIgnoreCase(name);
    }
    
    /**
     * Обновление разработчика
     */
    public DeveloperModel updateDeveloper(DeveloperModel developer) {
        return developerRepository.save(developer);
    }
    
    /**
     * Удаление разработчика по ID
     */
    public void deleteDeveloper(Long id) {
        developerRepository.deleteById(id);
    }
    
    /**
     * Проверка существования разработчика с указанным названием
     */
    public boolean isDeveloperExists(String name) {
        return developerRepository.findByName(name).isPresent();
    }
}
