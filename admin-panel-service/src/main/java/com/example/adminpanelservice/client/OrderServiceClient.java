package com.example.adminpanelservice.client;

import com.example.adminpanelservice.model.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "order-service")
public interface OrderServiceClient {
    
    // ========== ЗАКАЗЫ ==========
    @GetMapping("/api/orders")
    List<OrderModel> getAllOrders();
    
    @GetMapping("/api/orders/{id}")
    OrderModel getOrderById(@PathVariable Long id);
    
    @PostMapping("/api/orders")
    OrderModel createOrder(@RequestBody OrderModel order);
    
    @PutMapping("/api/orders/{id}")
    OrderModel updateOrder(@PathVariable Long id, @RequestBody OrderModel order);
    
    @DeleteMapping("/api/orders/{id}")
    void deleteOrder(@PathVariable Long id);
    
    // ========== ЧЕКИ ==========
    @GetMapping("/api/checks")
    List<CheckModel> getAllChecks();
    
    @GetMapping("/api/checks/{id}")
    CheckModel getCheckById(@PathVariable Long id);
    
    @PostMapping("/api/checks")
    CheckModel createCheck(@RequestBody CheckModel check);
    
    @PutMapping("/api/checks/{id}")
    CheckModel updateCheck(@PathVariable Long id, @RequestBody CheckModel check);
    
    @DeleteMapping("/api/checks/{id}")
    void deleteCheck(@PathVariable Long id);
    
    // ========== СПОСОБЫ ОПЛАТЫ ==========
    @GetMapping("/api/payment-methods")
    List<PaymentMethodModel> getAllPaymentMethods();
    
    @GetMapping("/api/payment-methods/{id}")
    PaymentMethodModel getPaymentMethodById(@PathVariable Long id);
    
    @PostMapping("/api/payment-methods")
    PaymentMethodModel createPaymentMethod(@RequestBody PaymentMethodModel paymentMethod);
    
    @PutMapping("/api/payment-methods/{id}")
    PaymentMethodModel updatePaymentMethod(@PathVariable Long id, @RequestBody PaymentMethodModel paymentMethod);
    
    @DeleteMapping("/api/payment-methods/{id}")
    void deletePaymentMethod(@PathVariable Long id);
}
