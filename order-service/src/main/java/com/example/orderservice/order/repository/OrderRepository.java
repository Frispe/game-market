package com.example.orderservice.order.repository;

import com.example.orderservice.order.model.OrderModel;
import com.example.orderservice.paymentMethod.model.PaymentMethodModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<OrderModel, Long> {
    
    /**
     * Поиск заказа по номеру
     */
    Optional<OrderModel> findByOrderNumber(String orderNumber);
    
    /**
     * Поиск заказов по ID пользователя
     */
    List<OrderModel> findByUserId(Long userId);
    
    /**
     * Поиск заказов по способу оплаты
     */
    List<OrderModel> findByPaymentMethod(PaymentMethodModel paymentMethod);
    
    /**
     * Поиск заказов с чеками
     */
    @Query("SELECT DISTINCT o FROM OrderModel o LEFT JOIN FETCH o.checks WHERE o.id = :id")
    Optional<OrderModel> findByIdWithChecks(@Param("id") Long id);
    
    /**
     * Поиск всех заказов с чеками
     */
    @Query("SELECT DISTINCT o FROM OrderModel o LEFT JOIN FETCH o.checks")
    List<OrderModel> findAllWithChecks();
    
    /**
     * Поиск заказов пользователя с чеками
     */
    @Query("SELECT DISTINCT o FROM OrderModel o LEFT JOIN FETCH o.checks WHERE o.userId = :userId")
    List<OrderModel> findByUserIdWithChecks(@Param("userId") Long userId);
}