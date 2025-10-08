package com.example.adminpanelservice.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CheckModel {
    private Long id;
    private String checkNumber;
    private BigDecimal amount;
    private LocalDateTime createdAt;
    private OrderModel order;

    // Конструкторы
    public CheckModel() {
        this.createdAt = LocalDateTime.now();
    }

    public CheckModel(String checkNumber, BigDecimal amount, OrderModel order) {
        this.checkNumber = checkNumber;
        this.amount = amount;
        this.order = order;
        this.createdAt = LocalDateTime.now();
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCheckNumber() {
        return checkNumber;
    }

    public void setCheckNumber(String checkNumber) {
        this.checkNumber = checkNumber;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public OrderModel getOrder() {
        return order;
    }

    public void setOrder(OrderModel order) {
        this.order = order;
    }

    @Override
    public String toString() {
        return "CheckModel{" +
                "id=" + id +
                ", checkNumber='" + checkNumber + '\'' +
                ", amount=" + amount +
                ", createdAt=" + createdAt +
                ", order=" + order +
                '}';
    }
}
