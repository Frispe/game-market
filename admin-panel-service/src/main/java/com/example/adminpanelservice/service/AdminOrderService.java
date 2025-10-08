package com.example.adminpanelservice.service;

import com.example.adminpanelservice.client.OrderServiceClient;
import com.example.adminpanelservice.model.OrderModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminOrderService {
    
    private static final Logger log = LoggerFactory.getLogger(AdminOrderService.class);
    
    @Autowired
    private OrderServiceClient orderServiceClient;
    
    public List<OrderModel> getAllOrders() {
        try {
            log.info("Получение всех заказов");
            return orderServiceClient.getAllOrders();
        } catch (Exception e) {
            log.error("Ошибка при получении заказов", e);
            return new ArrayList<>();
        }
    }
    
    public OrderModel getOrderById(Long id) {
        try {
            log.info("Получение заказа с ID: {}", id);
            return orderServiceClient.getOrderById(id);
        } catch (Exception e) {
            log.error("Ошибка при получении заказа с ID: {}", id, e);
            throw new RuntimeException("Не удалось получить заказ");
        }
    }
    
    public OrderModel createOrder(OrderModel order) {
        try {
            log.info("Создание заказа для пользователя: {}", order.getUserId());
            return orderServiceClient.createOrder(order);
        } catch (Exception e) {
            log.error("Ошибка при создании заказа для пользователя: {}", order.getUserId(), e);
            throw new RuntimeException("Не удалось создать заказ: " + e.getMessage());
        }
    }
    
    public OrderModel updateOrder(Long id, OrderModel order) {
        try {
            log.info("Обновление заказа с ID: {}", id);
            return orderServiceClient.updateOrder(id, order);
        } catch (Exception e) {
            log.error("Ошибка при обновлении заказа с ID: {}", id, e);
            throw new RuntimeException("Не удалось обновить заказ: " + e.getMessage());
        }
    }
    
    public void deleteOrder(Long id) {
        try {
            log.info("Удаление заказа с ID: {}", id);
            orderServiceClient.deleteOrder(id);
        } catch (Exception e) {
            log.error("Ошибка при удалении заказа с ID: {}", id, e);
            throw new RuntimeException("Не удалось удалить заказ: " + e.getMessage());
        }
    }
}

