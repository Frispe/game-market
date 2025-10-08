package com.example.gamecatalogservice.game_catalog.systemRequirements.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "system_requirements")
public class RequirmentModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Операционная система не может быть пустой")
    @Size(max = 100, message = "Операционная система не должна превышать 100 символов")
    @Column(name = "operating_system", nullable = false, length = 100)
    private String operatingSystem;
    
    @NotBlank(message = "Процессор не может быть пустым")
    @Size(max = 200, message = "Процессор не должен превышать 200 символов")
    @Column(name = "processor", nullable = false, length = 200)
    private String processor;
    
    @NotNull(message = "Память не может быть пустой")
    @Min(value = 1, message = "Память должна быть больше 0")
    @Column(name = "memory", nullable = false)
    private Integer memory;
    
    @NotBlank(message = "Видеокарта не может быть пустой")
    @Size(max = 200, message = "Видеокарта не должна превышать 200 символов")
    @Column(name = "graphics", nullable = false, length = 200)
    private String graphics;
    
    
    // Конструкторы
    public RequirmentModel() {}
    
    public RequirmentModel(String operatingSystem, String processor, Integer memory, String graphics) {
        this.operatingSystem = operatingSystem;
        this.processor = processor;
        this.memory = memory;
        this.graphics = graphics;
    }
    
    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getOperatingSystem() {
        return operatingSystem;
    }
    
    public void setOperatingSystem(String operatingSystem) {
        this.operatingSystem = operatingSystem;
    }
    
    public String getProcessor() {
        return processor;
    }
    
    public void setProcessor(String processor) {
        this.processor = processor;
    }
    
    public Integer getMemory() {
        return memory;
    }
    
    public void setMemory(Integer memory) {
        this.memory = memory;
    }
    
    public String getGraphics() {
        return graphics;
    }
    
    public void setGraphics(String graphics) {
        this.graphics = graphics;
    }
    
    
    @Override
    public String toString() {
        return "RequirmentModel{" +
                "id=" + id +
                ", operatingSystem='" + operatingSystem + '\'' +
                ", processor='" + processor + '\'' +
                ", memory='" + memory + '\'' +
                ", graphics='" + graphics + '\'' +
                '}';
    }
}
