package com.example.gamecatalogservice.order.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class OrderRequest {
    
    @NotNull(message = "ID игры обязателен")
    private Long gameId;
    
    @NotBlank(message = "Email обязателен")
    @Email(message = "Некорректный формат email")
    private String email;
    
    @NotBlank(message = "Способ оплаты обязателен")
    private String paymentMethod;
    
    private String notes;
    
    // Конструкторы
    public OrderRequest() {}
    
    public OrderRequest(Long gameId, String email, String paymentMethod) {
        this.gameId = gameId;
        this.email = email;
        this.paymentMethod = paymentMethod;
    }
    
    // Геттеры и сеттеры
    public Long getGameId() {
        return gameId;
    }
    
    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPaymentMethod() {
        return paymentMethod;
    }
    
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
    }
    
    @Override
    public String toString() {
        return "OrderRequest{" +
                "gameId=" + gameId +
                ", email='" + email + '\'' +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", notes='" + notes + '\'' +
                '}';
    }
}
