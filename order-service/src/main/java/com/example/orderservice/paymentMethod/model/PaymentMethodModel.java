package com.example.orderservice.paymentMethod.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "payment_methods")
public class PaymentMethodModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Название способа оплаты не может быть пустым")
    @Size(min = 2, max = 100, message = "Название должно содержать от 2 до 100 символов")
    @Column(name = "name", nullable = false, unique = true, length = 100)
    private String name;
    
    // Конструкторы
    public PaymentMethodModel() {}
    
    public PaymentMethodModel(String name) {
        this.name = name;
    }
    
    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        return "PaymentMethodModel{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
