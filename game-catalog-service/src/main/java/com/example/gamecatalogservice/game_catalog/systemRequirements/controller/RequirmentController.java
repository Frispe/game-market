package com.example.gamecatalogservice.game_catalog.systemRequirements.controller;

import com.example.gamecatalogservice.game_catalog.systemRequirements.model.RequirmentModel;
import com.example.gamecatalogservice.game_catalog.systemRequirements.service.RequirmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/system-requirements")
@CrossOrigin(origins = "*")
public class RequirmentController {
    
    @Autowired
    private RequirmentService requirmentService;
    
    /**
     * Создание новых системных требований
     * POST /api/system-requirements
     */
    @PostMapping
    public ResponseEntity<?> createSystemRequirements(@Valid @RequestBody RequirmentModel systemRequirements) {
        try {
            RequirmentModel createdRequirements = requirmentService.createSystemRequirements(systemRequirements);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdRequirements);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при создании системных требований: " + e.getMessage());
        }
    }
    
    /**
     * Получение системных требований по ID
     * GET /api/system-requirements/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getSystemRequirementsById(@PathVariable Long id) {
        Optional<RequirmentModel> systemRequirements = requirmentService.getSystemRequirementsById(id);
        if (systemRequirements.isPresent()) {
            return ResponseEntity.ok(systemRequirements.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Получение всех системных требований
     * GET /api/system-requirements
     */
    @GetMapping
    public ResponseEntity<List<RequirmentModel>> getAllSystemRequirements() {
        List<RequirmentModel> systemRequirements = requirmentService.getAllSystemRequirements();
        return ResponseEntity.ok(systemRequirements);
    }
    
    
    
    /**
     * Обновление системных требований
     * PUT /api/system-requirements/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateSystemRequirements(@PathVariable Long id, @Valid @RequestBody RequirmentModel systemRequirementsDetails) {
        try {
            Optional<RequirmentModel> existingRequirements = requirmentService.getSystemRequirementsById(id);
            if (!existingRequirements.isPresent()) {
                return ResponseEntity.notFound().build();
            }
            
            RequirmentModel systemRequirements = existingRequirements.get();
            systemRequirements.setOperatingSystem(systemRequirementsDetails.getOperatingSystem());
            systemRequirements.setProcessor(systemRequirementsDetails.getProcessor());
            systemRequirements.setMemory(systemRequirementsDetails.getMemory());
            systemRequirements.setGraphics(systemRequirementsDetails.getGraphics());
            
            RequirmentModel updatedRequirements = requirmentService.updateSystemRequirements(systemRequirements);
            return ResponseEntity.ok(updatedRequirements);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при обновлении системных требований: " + e.getMessage());
        }
    }
    
    /**
     * Удаление системных требований
     * DELETE /api/system-requirements/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSystemRequirements(@PathVariable Long id) {
        try {
            Optional<RequirmentModel> systemRequirements = requirmentService.getSystemRequirementsById(id);
            if (!systemRequirements.isPresent()) {
                return ResponseEntity.notFound().build();
            }
            
            requirmentService.deleteSystemRequirements(id);
            return ResponseEntity.ok("Системные требования успешно удалены");
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при удалении системных требований: " + e.getMessage());
        }
    }
}
