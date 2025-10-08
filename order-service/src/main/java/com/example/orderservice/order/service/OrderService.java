package com.example.orderservice.order.service;

import com.example.orderservice.order.model.OrderModel;
import com.example.orderservice.order.repository.OrderRepository;
import com.example.orderservice.paymentMethod.model.PaymentMethodModel;
import com.example.orderservice.check.model.CheckModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    public OrderModel createOrder(OrderModel order) {
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus("PENDING");
        return orderRepository.save(order);
    }
    
    public Optional<OrderModel> getOrderById(Long id) {
        return orderRepository.findById(id);
    }
    
    public Optional<OrderModel> getOrderByIdWithChecks(Long id) {
        return orderRepository.findByIdWithChecks(id);
    }
    
    public Optional<OrderModel> getOrderByNumber(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber);
    }
    
    public List<OrderModel> getAllOrders() {
        return orderRepository.findAll();
    }
    
    public List<OrderModel> getAllOrdersWithChecks() {
        return orderRepository.findAllWithChecks();
    }
    
    public List<OrderModel> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId);
    }
    
    public List<OrderModel> getOrdersByUserIdWithChecks(Long userId) {
        return orderRepository.findByUserIdWithChecks(userId);
    }
    
    public List<OrderModel> getOrdersByPaymentMethod(PaymentMethodModel paymentMethod) {
        return orderRepository.findByPaymentMethod(paymentMethod);
    }
    
    public OrderModel updateOrder(OrderModel order) {
        return orderRepository.save(order);
    }
    
    public OrderModel updateOrderStatus(Long id, String status) {
        Optional<OrderModel> orderOpt = orderRepository.findById(id);
        if (orderOpt.isPresent()) {
            OrderModel order = orderOpt.get();
            order.setStatus(status);
            return orderRepository.save(order);
        }
        return null;
    }
    
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
    
    public boolean isOrderNumberExists(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber).isPresent();
    }
}
