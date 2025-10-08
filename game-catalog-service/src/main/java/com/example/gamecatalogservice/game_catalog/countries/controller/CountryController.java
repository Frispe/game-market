package com.example.gamecatalogservice.game_catalog.countries.controller;

import com.example.gamecatalogservice.game_catalog.countries.model.CountryModel;
import com.example.gamecatalogservice.game_catalog.countries.service.CountryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/countries")
@CrossOrigin(origins = "*")
public class CountryController {
    
    @Autowired
    private CountryService countryService;
    
    /**
     * Создание новой страны
     * POST /api/countries
     */
    @PostMapping
    public ResponseEntity<?> createCountry(@Valid @RequestBody CountryModel country) {
        try {
            CountryModel createdCountry = countryService.createCountry(country);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdCountry);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при создании страны: " + e.getMessage());
        }
    }
    
    /**
     * Получение страны по ID
     * GET /api/countries/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getCountryById(@PathVariable Long id) {
        Optional<CountryModel> country = countryService.getCountryById(id);
        if (country.isPresent()) {
            return ResponseEntity.ok(country.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Получение страны по названию
     * GET /api/countries/name/{name}
     */
    @GetMapping("/name/{name}")
    public ResponseEntity<?> getCountryByName(@PathVariable String name) {
        Optional<CountryModel> country = countryService.getCountryByName(name);
        if (country.isPresent()) {
            return ResponseEntity.ok(country.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Получение всех стран
     * GET /api/countries
     */
    @GetMapping
    public ResponseEntity<List<CountryModel>> getAllCountries() {
        List<CountryModel> countries = countryService.getAllCountries();
        return ResponseEntity.ok(countries);
    }
    
    /**
     * Поиск стран по названию (частичное совпадение)
     * GET /api/countries/search/{name}
     */
    @GetMapping("/search/{name}")
    public ResponseEntity<List<CountryModel>> searchCountriesByName(@PathVariable String name) {
        List<CountryModel> countries = countryService.searchCountriesByName(name);
        return ResponseEntity.ok(countries);
    }
    
    /**
     * Обновление страны
     * PUT /api/countries/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCountry(@PathVariable Long id, @Valid @RequestBody CountryModel countryDetails) {
        try {
            Optional<CountryModel> existingCountry = countryService.getCountryById(id);
            if (!existingCountry.isPresent()) {
                return ResponseEntity.notFound().build();
            }
            
            CountryModel country = existingCountry.get();
            country.setName(countryDetails.getName());
            
            CountryModel updatedCountry = countryService.updateCountry(country);
            return ResponseEntity.ok(updatedCountry);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при обновлении страны: " + e.getMessage());
        }
    }
    
    /**
     * Удаление страны
     * DELETE /api/countries/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCountry(@PathVariable Long id) {
        try {
            Optional<CountryModel> country = countryService.getCountryById(id);
            if (!country.isPresent()) {
                return ResponseEntity.notFound().build();
            }
            
            countryService.deleteCountry(id);
            return ResponseEntity.ok("Страна успешно удалена");
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при удалении страны: " + e.getMessage());
        }
    }
    
}
