package com.example.orderservice.paymentMethod.controller;

import com.example.orderservice.paymentMethod.model.PaymentMethodModel;
import com.example.orderservice.paymentMethod.service.PaymentMethodService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/payment-methods")
@CrossOrigin(origins = "*")
public class PaymentMethodController {
    
    @Autowired
    private PaymentMethodService paymentMethodService;
    
    /**
     * Создание нового способа оплаты
     * POST /api/payment-methods
     */
    @PostMapping
    public ResponseEntity<?> createPaymentMethod(@Valid @RequestBody PaymentMethodModel paymentMethod) {
        try {
            PaymentMethodModel createdPaymentMethod = paymentMethodService.createPaymentMethod(paymentMethod);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdPaymentMethod);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при создании способа оплаты: " + e.getMessage());
        }
    }
    
    /**
     * Получение способа оплаты по ID
     * GET /api/payment-methods/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getPaymentMethodById(@PathVariable Long id) {
        Optional<PaymentMethodModel> paymentMethod = paymentMethodService.getPaymentMethodById(id);
        if (paymentMethod.isPresent()) {
            return ResponseEntity.ok(paymentMethod.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Получение способа оплаты по названию
     * GET /api/payment-methods/name/{name}
     */
    @GetMapping("/name/{name}")
    public ResponseEntity<?> getPaymentMethodByName(@PathVariable String name) {
        Optional<PaymentMethodModel> paymentMethod = paymentMethodService.getPaymentMethodByName(name);
        if (paymentMethod.isPresent()) {
            return ResponseEntity.ok(paymentMethod.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Получение всех способов оплаты
     * GET /api/payment-methods
     */
    @GetMapping
    public ResponseEntity<List<PaymentMethodModel>> getAllPaymentMethods() {
        List<PaymentMethodModel> paymentMethods = paymentMethodService.getAllPaymentMethods();
        return ResponseEntity.ok(paymentMethods);
    }
    
    /**
     * Поиск способов оплаты по названию (частичное совпадение)
     * GET /api/payment-methods/search/{name}
     */
    @GetMapping("/search/{name}")
    public ResponseEntity<List<PaymentMethodModel>> searchPaymentMethodsByName(@PathVariable String name) {
        List<PaymentMethodModel> paymentMethods = paymentMethodService.searchPaymentMethodsByName(name);
        return ResponseEntity.ok(paymentMethods);
    }
    
    /**
     * Обновление способа оплаты
     * PUT /api/payment-methods/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updatePaymentMethod(@PathVariable Long id, @Valid @RequestBody PaymentMethodModel paymentMethod) {
        try {
            paymentMethod.setId(id);
            PaymentMethodModel updatedPaymentMethod = paymentMethodService.updatePaymentMethod(paymentMethod);
            return ResponseEntity.ok(updatedPaymentMethod);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при обновлении способа оплаты: " + e.getMessage());
        }
    }
    
    /**
     * Удаление способа оплаты
     * DELETE /api/payment-methods/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePaymentMethod(@PathVariable Long id) {
        try {
            paymentMethodService.deletePaymentMethod(id);
            return ResponseEntity.ok().body("Способ оплаты успешно удален");
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при удалении способа оплаты: " + e.getMessage());
        }
    }
}
