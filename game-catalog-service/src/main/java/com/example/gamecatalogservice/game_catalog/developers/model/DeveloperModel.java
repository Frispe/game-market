package com.example.gamecatalogservice.game_catalog.developers.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "developers")
public class DeveloperModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank()
    @Size(min = 2, max = 100, message = "Название должно содержать от 2 до 100 символов")
    @Column(name = "name", nullable = false, length = 100)
    private String name;
    
    @NotBlank()
    @Column(name = "country", nullable = false, length = 100)
    private String country;


    public DeveloperModel() {
    }

    public DeveloperModel(Long id, String name, String country) {
        this.id = id;
        this.name = name;
        this.country = country;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public @NotBlank() @Size(min = 2, max = 100, message = "Название должно содержать от 2 до 100 символов") String getName() {
        return name;
    }

    public void setName(@NotBlank() @Size(min = 2, max = 100, message = "Название должно содержать от 2 до 100 символов") String name) {
        this.name = name;
    }

    public @NotBlank() String getCountry() {
        return country;
    }

    public void setCountry(@NotBlank() String country) {
        this.country = country;
    }
}
