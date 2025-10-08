package com.example.gamecatalogservice.game_catalog.systemRequirements.service;

import com.example.gamecatalogservice.game_catalog.systemRequirements.model.RequirmentModel;
import com.example.gamecatalogservice.game_catalog.systemRequirements.repository.RequirmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RequirmentService {
    
    @Autowired
    private RequirmentRepository requirmentRepository;
    
    /**
     * Создание новых системных требований
     */
    public RequirmentModel createSystemRequirements(RequirmentModel systemRequirements) {
        return requirmentRepository.save(systemRequirements);
    }
    
    /**
     * Получение системных требований по ID
     */
    public Optional<RequirmentModel> getSystemRequirementsById(Long id) {
        return requirmentRepository.findById(id);
    }
    
    /**
     * Получение всех системных требований
     */
    public List<RequirmentModel> getAllSystemRequirements() {
        return requirmentRepository.findAll();
    }
    
    
    
    /**
     * Обновление системных требований
     */
    public RequirmentModel updateSystemRequirements(RequirmentModel systemRequirements) {
        return requirmentRepository.save(systemRequirements);
    }
    
    /**
     * Удаление системных требований по ID
     */
    public void deleteSystemRequirements(Long id) {
        requirmentRepository.deleteById(id);
    }
}
