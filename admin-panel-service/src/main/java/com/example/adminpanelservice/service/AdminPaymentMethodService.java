package com.example.adminpanelservice.service;

import com.example.adminpanelservice.client.OrderServiceClient;
import com.example.adminpanelservice.model.PaymentMethodModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminPaymentMethodService {
    
    private static final Logger log = LoggerFactory.getLogger(AdminPaymentMethodService.class);
    
    @Autowired
    private OrderServiceClient orderServiceClient;
    
    public List<PaymentMethodModel> getAllPaymentMethods() {
        try {
            log.info("Получение всех способов оплаты");
            return orderServiceClient.getAllPaymentMethods();
        } catch (Exception e) {
            log.error("Ошибка при получении способов оплаты", e);
            return new ArrayList<>();
        }
    }
    
    public PaymentMethodModel getPaymentMethodById(Long id) {
        try {
            log.info("Получение способа оплаты с ID: {}", id);
            return orderServiceClient.getPaymentMethodById(id);
        } catch (Exception e) {
            log.error("Ошибка при получении способа оплаты с ID: {}", id, e);
            throw new RuntimeException("Не удалось получить способ оплаты");
        }
    }
    
    public PaymentMethodModel createPaymentMethod(PaymentMethodModel paymentMethod) {
        try {
            log.info("Создание способа оплаты: {}", paymentMethod.getName());
            return orderServiceClient.createPaymentMethod(paymentMethod);
        } catch (Exception e) {
            log.error("Ошибка при создании способа оплаты: {}", paymentMethod.getName(), e);
            throw new RuntimeException("Не удалось создать способ оплаты: " + e.getMessage());
        }
    }
    
    public PaymentMethodModel updatePaymentMethod(Long id, PaymentMethodModel paymentMethod) {
        try {
            log.info("Обновление способа оплаты с ID: {}", id);
            return orderServiceClient.updatePaymentMethod(id, paymentMethod);
        } catch (Exception e) {
            log.error("Ошибка при обновлении способа оплаты с ID: {}", id, e);
            throw new RuntimeException("Не удалось обновить способ оплаты: " + e.getMessage());
        }
    }
    
    public void deletePaymentMethod(Long id) {
        try {
            log.info("Удаление способа оплаты с ID: {}", id);
            orderServiceClient.deletePaymentMethod(id);
        } catch (Exception e) {
            log.error("Ошибка при удалении способа оплаты с ID: {}", id, e);
            throw new RuntimeException("Не удалось удалить способ оплаты: " + e.getMessage());
        }
    }
}
