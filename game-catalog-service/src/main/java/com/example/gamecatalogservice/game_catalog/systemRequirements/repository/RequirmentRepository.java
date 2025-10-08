package com.example.gamecatalogservice.game_catalog.systemRequirements.repository;

import com.example.gamecatalogservice.game_catalog.systemRequirements.model.RequirmentModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RequirmentRepository extends JpaRepository<RequirmentModel, Long> {
    
}
