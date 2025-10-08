package com.example.orderservice.paymentMethod.service;

import com.example.orderservice.paymentMethod.model.PaymentMethodModel;
import com.example.orderservice.paymentMethod.repository.PaymentMethodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentMethodService {
    
    @Autowired
    private PaymentMethodRepository paymentMethodRepository;

    public PaymentMethodModel createPaymentMethod(PaymentMethodModel paymentMethod) {
        return paymentMethodRepository.save(paymentMethod);
    }
    
    /**
     * Получение способа оплаты по ID
     */
    public Optional<PaymentMethodModel> getPaymentMethodById(Long id) {
        return paymentMethodRepository.findById(id);
    }
    
    /**
     * Получение способа оплаты по названию
     */
    public Optional<PaymentMethodModel> getPaymentMethodByName(String name) {
        return paymentMethodRepository.findByName(name);
    }
    
    /**
     * Получение всех способов оплаты
     */
    public List<PaymentMethodModel> getAllPaymentMethods() {
        return paymentMethodRepository.findAll();
    }
    
    /**
     * Поиск способов оплаты по названию (частичное совпадение)
     */
    public List<PaymentMethodModel> searchPaymentMethodsByName(String name) {
        return paymentMethodRepository.findByNameContainingIgnoreCase(name);
    }
    
    /**
     * Обновление способа оплаты
     */
    public PaymentMethodModel updatePaymentMethod(PaymentMethodModel paymentMethod) {
        return paymentMethodRepository.save(paymentMethod);
    }
    
    /**
     * Удаление способа оплаты по ID
     */
    public void deletePaymentMethod(Long id) {
        paymentMethodRepository.deleteById(id);
    }
    
    /**
     * Проверка существования способа оплаты с указанным названием
     */
    public boolean isNameExists(String name) {
        return paymentMethodRepository.findByName(name).isPresent();
    }
}
