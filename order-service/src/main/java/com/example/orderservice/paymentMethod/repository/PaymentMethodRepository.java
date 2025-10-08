package com.example.orderservice.paymentMethod.repository;

import com.example.orderservice.paymentMethod.model.PaymentMethodModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentMethodRepository extends JpaRepository<PaymentMethodModel, Long> {
    
    /**
     * Поиск способа оплаты по названию
     */
    Optional<PaymentMethodModel> findByName(String name);
    
    /**
     * Поиск способов оплаты по названию (частичное совпадение)
     */
    List<PaymentMethodModel> findByNameContainingIgnoreCase(String name);
}