package com.example.orderservice.check.model;

import com.example.orderservice.order.model.OrderModel;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.DecimalMin;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "checks")
public class CheckModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Номер чека не может быть пустым")
    @Size(min = 1, max = 50, message = "Номер чека должен содержать от 1 до 50 символов")
    @Column(name = "check_number", nullable = false, unique = true, length = 50)
    private String checkNumber;
    
    @NotNull(message = "Сумма не может быть пустой")
    @DecimalMin(value = "0.0", inclusive = false, message = "Сумма должна быть больше 0")
    @Column(name = "amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;
    
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
    
    @NotNull(message = "Заказ не может быть пустым")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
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
