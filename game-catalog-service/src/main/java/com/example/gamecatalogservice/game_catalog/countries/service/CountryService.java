package com.example.gamecatalogservice.game_catalog.countries.service;

import com.example.gamecatalogservice.game_catalog.countries.model.CountryModel;
import com.example.gamecatalogservice.game_catalog.countries.repository.CountryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CountryService {
    
    @Autowired
    private CountryRepository countryRepository;
    
    /**
     * Создание новой страны
     */
    public CountryModel createCountry(CountryModel country) {
        return countryRepository.save(country);
    }
    
    /**
     * Получение страны по ID
     */
    public Optional<CountryModel> getCountryById(Long id) {
        return countryRepository.findById(id);
    }
    
    /**
     * Получение страны по названию
     */
    public Optional<CountryModel> getCountryByName(String name) {
        return countryRepository.findByName(name);
    }
    
    /**
     * Получение всех стран
     */
    public List<CountryModel> getAllCountries() {
        return countryRepository.findAll();
    }
    
    /**
     * Поиск стран по названию (частичное совпадение)
     */
    public List<CountryModel> searchCountriesByName(String name) {
        return countryRepository.findByNameContainingIgnoreCase(name);
    }
    
    /**
     * Обновление страны
     */
    public CountryModel updateCountry(CountryModel country) {
        return countryRepository.save(country);
    }
    
    /**
     * Удаление страны по ID
     */
    public void deleteCountry(Long id) {
        countryRepository.deleteById(id);
    }
    
}
