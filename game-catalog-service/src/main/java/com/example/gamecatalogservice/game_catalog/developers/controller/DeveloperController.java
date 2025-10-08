package com.example.gamecatalogservice.game_catalog.developers.controller;

import com.example.gamecatalogservice.game_catalog.developers.model.DeveloperModel;
import com.example.gamecatalogservice.game_catalog.developers.service.DeveloperService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/developers")
@CrossOrigin(origins = "*")
public class DeveloperController {
    
    @Autowired
    private DeveloperService developerService;
    
    /**
     * Создание нового разработчика
     * POST /api/developers
     */
    @PostMapping
    public ResponseEntity<?> createDeveloper(@Valid @RequestBody DeveloperModel developer) {
        try {
            // Проверяем, не существует ли уже разработчик с таким названием
            if (developerService.isDeveloperExists(developer.getName())) {
                return ResponseEntity.badRequest()
                    .body("Разработчик с названием '" + developer.getName() + "' уже существует");
            }
            
            DeveloperModel createdDeveloper = developerService.createDeveloper(developer);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdDeveloper);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при создании разработчика: " + e.getMessage());
        }
    }
    
    /**
     * Получение разработчика по ID
     * GET /api/developers/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getDeveloperById(@PathVariable Long id) {
        Optional<DeveloperModel> developer = developerService.getDeveloperById(id);
        if (developer.isPresent()) {
            return ResponseEntity.ok(developer.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Получение разработчика по названию
     * GET /api/developers/name/{name}
     */
    @GetMapping("/name/{name}")
    public ResponseEntity<?> getDeveloperByName(@PathVariable String name) {
        Optional<DeveloperModel> developer = developerService.getDeveloperByName(name);
        if (developer.isPresent()) {
            return ResponseEntity.ok(developer.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Получение всех разработчиков
     * GET /api/developers
     */
    @GetMapping
    public ResponseEntity<List<DeveloperModel>> getAllDevelopers() {
        List<DeveloperModel> developers = developerService.getAllDevelopers();
        return ResponseEntity.ok(developers);
    }
    
    /**
     * Получение разработчиков по стране
     * GET /api/developers/country/{country}
     */
    @GetMapping("/country/{country}")
    public ResponseEntity<List<DeveloperModel>> getDevelopersByCountry(@PathVariable String country) {
        List<DeveloperModel> developers = developerService.getDevelopersByCountry(country);
        return ResponseEntity.ok(developers);
    }
    
    /**
     * Поиск разработчиков по названию (частичное совпадение)
     * GET /api/developers/search/{name}
     */
    @GetMapping("/search/{name}")
    public ResponseEntity<List<DeveloperModel>> searchDevelopersByName(@PathVariable String name) {
        List<DeveloperModel> developers = developerService.searchDevelopersByName(name);
        return ResponseEntity.ok(developers);
    }
    
    /**
     * Обновление разработчика
     * PUT /api/developers/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateDeveloper(@PathVariable Long id, @Valid @RequestBody DeveloperModel developerDetails) {
        try {
            Optional<DeveloperModel> existingDeveloper = developerService.getDeveloperById(id);
            if (!existingDeveloper.isPresent()) {
                return ResponseEntity.notFound().build();
            }
            
            DeveloperModel developer = existingDeveloper.get();
            developer.setName(developerDetails.getName());
            developer.setCountry(developerDetails.getCountry());
            
            DeveloperModel updatedDeveloper = developerService.updateDeveloper(developer);
            return ResponseEntity.ok(updatedDeveloper);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при обновлении разработчика: " + e.getMessage());
        }
    }
    
    /**
     * Удаление разработчика
     * DELETE /api/developers/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteDeveloper(@PathVariable Long id) {
        try {
            Optional<DeveloperModel> developer = developerService.getDeveloperById(id);
            if (!developer.isPresent()) {
                return ResponseEntity.notFound().build();
            }
            
            developerService.deleteDeveloper(id);
            return ResponseEntity.ok("Разработчик успешно удален");
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при удалении разработчика: " + e.getMessage());
        }
    }
    
    /**
     * Проверка существования разработчика
     * GET /api/developers/check/{name}
     */
    @GetMapping("/check/{name}")
    public ResponseEntity<Boolean> checkDeveloperExists(@PathVariable String name) {
        boolean exists = developerService.isDeveloperExists(name);
        return ResponseEntity.ok(exists);
    }
}
