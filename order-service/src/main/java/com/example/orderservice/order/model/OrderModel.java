package com.example.orderservice.order.model;

import com.example.orderservice.paymentMethod.model.PaymentMethodModel;
import com.example.orderservice.check.model.CheckModel;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.DecimalMin;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
public class OrderModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Номер заказа не может быть пустым")
    @Size(min = 1, max = 50, message = "Номер заказа должен содержать от 1 до 50 символов")
    @Column(name = "order_number", nullable = false, unique = true, length = 50)
    private String orderNumber;
    
    @NotNull(message = "ID пользователя не может быть пустым")
    @Column(name = "user_id", nullable = false)
    private Long userId;
    
    @NotNull(message = "ID игры не может быть пустым")
    @Column(name = "game_id", nullable = false)
    private Long gameId;
    
    @NotNull(message = "Сумма заказа не может быть пустой")
    @DecimalMin(value = "0.0", inclusive = false, message = "Сумма заказа должна быть больше 0")
    @Column(name = "total_amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalAmount;
    
    @NotNull(message = "Способ оплаты не может быть пустым")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "payment_method_id", nullable = false)
    private PaymentMethodModel paymentMethod;
    
    @NotBlank(message = "Статус заказа не может быть пустым")
    @Size(max = 20, message = "Статус заказа не должен превышать 20 символов")
    @Column(name = "status", nullable = false, length = 20)
    private String status; // PENDING, PAID, CANCELLED, COMPLETED
    
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<CheckModel> checks;
    
    @Column(name = "created_at", nullable = false)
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
