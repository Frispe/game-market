package com.example.orderservice.check.controller;

import com.example.orderservice.check.model.CheckModel;
import com.example.orderservice.check.service.CheckService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/checks")
@CrossOrigin(origins = "*")
public class CheckController {
    
    @Autowired
    private CheckService checkService;
    
    @PostMapping
    public ResponseEntity<?> createCheck(@Valid @RequestBody CheckModel check) {
        try {
            CheckModel createdCheck = checkService.createCheck(check);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdCheck);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при создании чека: " + e.getMessage());
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getCheckById(@PathVariable Long id) {
        Optional<CheckModel> check = checkService.getCheckById(id);
        if (check.isPresent()) {
            return ResponseEntity.ok(check.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/number/{checkNumber}")
    public ResponseEntity<?> getCheckByNumber(@PathVariable String checkNumber) {
        Optional<CheckModel> check = checkService.getCheckByNumber(checkNumber);
        if (check.isPresent()) {
            return ResponseEntity.ok(check.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping
    public ResponseEntity<List<CheckModel>> getAllChecks() {
        List<CheckModel> checks = checkService.getAllChecks();
        return ResponseEntity.ok(checks);
    }
    
    @GetMapping("/amount/{amount}")
    public ResponseEntity<List<CheckModel>> getChecksByAmount(@PathVariable BigDecimal amount) {
        List<CheckModel> checks = checkService.getChecksByAmount(amount);
        return ResponseEntity.ok(checks);
    }
    
    @GetMapping("/with-orders")
    public ResponseEntity<List<CheckModel>> getAllChecksWithOrders() {
        List<CheckModel> checks = checkService.getAllChecksWithOrders();
        return ResponseEntity.ok(checks);
    }
    
    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<CheckModel>> getChecksByOrderId(@PathVariable Long orderId) {
        List<CheckModel> checks = checkService.getChecksByOrderId(orderId);
        return ResponseEntity.ok(checks);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCheck(@PathVariable Long id, @Valid @RequestBody CheckModel check) {
        try {
            check.setId(id);
            CheckModel updatedCheck = checkService.updateCheck(check);
            return ResponseEntity.ok(updatedCheck);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при обновлении чека: " + e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCheck(@PathVariable Long id) {
        try {
            checkService.deleteCheck(id);
            return ResponseEntity.ok().body("Чек успешно удален");
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Ошибка при удалении чека: " + e.getMessage());
        }
    }
}
