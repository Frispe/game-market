package com.example.adminpanelservice.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderModel {
    private Long id;
    private String orderNumber;
    private Long userId;
    private Long gameId;
    private BigDecimal totalAmount;
    private PaymentMethodModel paymentMethod;
    private String status;
    private List<CheckModel> checks;
    private LocalDateTime createdAt;

    // Конструкторы
    public OrderModel() {
        this.createdAt = LocalDateTime.now();
        this.status = "PENDING";
    }

    public OrderModel(String orderNumber, Long userId, Long gameId, BigDecimal totalAmount, PaymentMethodModel paymentMethod) {
        this.orderNumber = orderNumber;
        this.userId = userId;
        this.gameId = gameId;
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;
        this.createdAt = LocalDateTime.now();
        this.status = "PENDING";
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public PaymentMethodModel getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethodModel paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public List<CheckModel> getChecks() {
        return checks;
    }

    public void setChecks(List<CheckModel> checks) {
        this.checks = checks;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "OrderModel{" +
                "id=" + id +
                ", orderNumber='" + orderNumber + '\'' +
                ", userId=" + userId +
                ", gameId=" + gameId +
                ", totalAmount=" + totalAmount +
                ", paymentMethod=" + paymentMethod +
                ", status='" + status + '\'' +
                ", checks=" + checks +
                ", createdAt=" + createdAt +
                '}';
    }
}
