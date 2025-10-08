package com.example.orderservice.check.repository;

import com.example.orderservice.check.model.CheckModel;
import com.example.orderservice.order.model.OrderModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface CheckRepository extends JpaRepository<CheckModel, Long> {
    
    /**
     * Поиск чека по номеру
     */
    Optional<CheckModel> findByCheckNumber(String checkNumber);
    
    /**
     * Поиск чеков по сумме (точное совпадение)
     */
    List<CheckModel> findByAmount(BigDecimal amount);
    
    /**
     * Поиск чеков по заказу
     */
    List<CheckModel> findByOrder(OrderModel order);
    
    /**
     * Поиск чеков по ID заказа
     */
    List<CheckModel> findByOrderId(Long orderId);
    
    /**
     * Поиск всех чеков с заказами
     */
    @Query("SELECT c FROM CheckModel c LEFT JOIN FETCH c.order")
    List<CheckModel> findAllWithOrders();
    
    /**
     * Поиск чеков по заказу с загрузкой заказа
     */
    @Query("SELECT c FROM CheckModel c LEFT JOIN FETCH c.order WHERE c.order = :order")
    List<CheckModel> findByOrderWithOrder(@Param("order") OrderModel order);
}