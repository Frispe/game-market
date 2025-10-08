package com.example.adminpanelservice.model;

public class RequirementModel {
    private Long id;
    private String operatingSystem;
    private String processor;
    private Integer memory;
    private String graphics;

    // Конструкторы
    public RequirementModel() {}

    public RequirementModel(String operatingSystem, String processor, Integer memory, String graphics) {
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
        return "RequirementModel{" +
                "id=" + id +
                ", operatingSystem='" + operatingSystem + '\'' +
                ", processor='" + processor + '\'' +
                ", memory=" + memory +
                ", graphics='" + graphics + '\'' +
                '}';
    }
}

