package com.example.adminpanelservice.service;

import com.example.adminpanelservice.client.GameServiceClient;
import com.example.adminpanelservice.model.CountryModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminCountryService {
    
    private static final Logger log = LoggerFactory.getLogger(AdminCountryService.class);
    
    @Autowired
    private GameServiceClient gameServiceClient;
    
    public List<CountryModel> getAllCountries() {
        try {
            log.info("Получение всех стран");
            return gameServiceClient.getAllCountries();
        } catch (Exception e) {
            log.error("Ошибка при получении стран", e);
            return new ArrayList<>();
        }
    }
    
    public CountryModel getCountryById(Long id) {
        try {
            log.info("Получение страны с ID: {}", id);
            return gameServiceClient.getCountryById(id);
        } catch (Exception e) {
            log.error("Ошибка при получении страны с ID: {}", id, e);
            throw new RuntimeException("Не удалось получить страну");
        }
    }
    
    public CountryModel createCountry(CountryModel country) {
        try {
            log.info("Создание страны: {}", country.getName());
            return gameServiceClient.createCountry(country);
        } catch (Exception e) {
            log.error("Ошибка при создании страны: {}", country.getName(), e);
            throw new RuntimeException("Не удалось создать страну: " + e.getMessage());
        }
    }
    
    public CountryModel updateCountry(Long id, CountryModel country) {
        try {
            log.info("Обновление страны с ID: {}", id);
            return gameServiceClient.updateCountry(id, country);
        } catch (Exception e) {
            log.error("Ошибка при обновлении страны с ID: {}", id, e);
            throw new RuntimeException("Не удалось обновить страну: " + e.getMessage());
        }
    }
    
    public void deleteCountry(Long id) {
        try {
            log.info("Удаление страны с ID: {}", id);
            gameServiceClient.deleteCountry(id);
        } catch (Exception e) {
            log.error("Ошибка при удалении страны с ID: {}", id, e);
            throw new RuntimeException("Не удалось удалить страну: " + e.getMessage());
        }
    }
}
