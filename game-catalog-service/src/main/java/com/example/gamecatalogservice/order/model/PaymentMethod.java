package com.example.gamecatalogservice.order.model;

public class PaymentMethod {
    
    private String id;
    private String name;
    private String description;
    
    // Конструкторы
    public PaymentMethod() {}
    
    public PaymentMethod(String id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }
    
    // Геттеры и сеттеры
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    @Override
    public String toString() {
        return "PaymentMethod{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}

