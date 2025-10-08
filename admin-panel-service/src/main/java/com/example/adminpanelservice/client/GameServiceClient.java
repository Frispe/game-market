package com.example.adminpanelservice.client;

import com.example.adminpanelservice.model.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "game-catalog-service")
public interface GameServiceClient {
    
    // ========== ИГРЫ ==========
    @GetMapping("/api/games")
    List<GamesModel> getAllGames();
    
    @GetMapping("/api/games/{id}")
    GamesModel getGameById(@PathVariable Long id);
    
    @PostMapping("/api/games")
    GamesModel createGame(@RequestBody GamesModel game);
    
    @PutMapping("/api/games/{id}")
    GamesModel updateGame(@PathVariable Long id, @RequestBody GamesModel game);
    
    @DeleteMapping("/api/games/{id}")
    void deleteGame(@PathVariable Long id);
    
    // ========== КАТЕГОРИИ ==========
    @GetMapping("/api/categories")
    List<CategoryModel> getAllCategories();
    
    @GetMapping("/api/categories/{id}")
    CategoryModel getCategoryById(@PathVariable Long id);
    
    @PostMapping("/api/categories")
    CategoryModel createCategory(@RequestBody CategoryModel category);
    
    @PutMapping("/api/categories/{id}")
    CategoryModel updateCategory(@PathVariable Long id, @RequestBody CategoryModel category);
    
    @DeleteMapping("/api/categories/{id}")
    void deleteCategory(@PathVariable Long id);
    
    // ========== РАЗРАБОТЧИКИ ==========
    @GetMapping("/api/developers")
    List<DeveloperModel> getAllDevelopers();
    
    @GetMapping("/api/developers/{id}")
    DeveloperModel getDeveloperById(@PathVariable Long id);
    
    @PostMapping("/api/developers")
    DeveloperModel createDeveloper(@RequestBody DeveloperModel developer);
    
    @PutMapping("/api/developers/{id}")
    DeveloperModel updateDeveloper(@PathVariable Long id, @RequestBody DeveloperModel developer);
    
    @DeleteMapping("/api/developers/{id}")
    void deleteDeveloper(@PathVariable Long id);
    
    // ========== СТРАНЫ ==========
    @GetMapping("/api/countries")
    List<CountryModel> getAllCountries();
    
    @GetMapping("/api/countries/{id}")
    CountryModel getCountryById(@PathVariable Long id);
    
    @PostMapping("/api/countries")
    CountryModel createCountry(@RequestBody CountryModel country);
    
    @PutMapping("/api/countries/{id}")
    CountryModel updateCountry(@PathVariable Long id, @RequestBody CountryModel country);
    
    @DeleteMapping("/api/countries/{id}")
    void deleteCountry(@PathVariable Long id);
    
    // ========== СИСТЕМНЫЕ ТРЕБОВАНИЯ ==========
    @GetMapping("/api/system-requirements")
    List<RequirementModel> getAllRequirements();
    
    @GetMapping("/api/system-requirements/{id}")
    RequirementModel getRequirementById(@PathVariable Long id);
    
    @PostMapping("/api/system-requirements")
    RequirementModel createRequirement(@RequestBody RequirementModel requirement);
    
    @PutMapping("/api/system-requirements/{id}")
    RequirementModel updateRequirement(@PathVariable Long id, @RequestBody RequirementModel requirement);
    
    @DeleteMapping("/api/system-requirements/{id}")
    void deleteRequirement(@PathVariable Long id);
}
