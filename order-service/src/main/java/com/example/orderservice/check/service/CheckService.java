package com.example.orderservice.check.service;

import com.example.orderservice.check.model.CheckModel;
import com.example.orderservice.check.repository.CheckRepository;
import com.example.orderservice.order.model.OrderModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class CheckService {
    
    @Autowired
    private CheckRepository checkRepository;
    
    public CheckModel createCheck(CheckModel check) {
        return checkRepository.save(check);
    }
    
    public Optional<CheckModel> getCheckById(Long id) {
        return checkRepository.findById(id);
    }
    
    public Optional<CheckModel> getCheckByNumber(String checkNumber) {
        return checkRepository.findByCheckNumber(checkNumber);
    }
    
    public List<CheckModel> getAllChecks() {
        return checkRepository.findAll();
    }
    
    public List<CheckModel> getAllChecksWithOrders() {
        return checkRepository.findAllWithOrders();
    }
    
    public List<CheckModel> getChecksByAmount(BigDecimal amount) {
        return checkRepository.findByAmount(amount);
    }
    
    public List<CheckModel> getChecksByOrder(OrderModel order) {
        return checkRepository.findByOrder(order);
    }
    
    public List<CheckModel> getChecksByOrderId(Long orderId) {
        return checkRepository.findByOrderId(orderId);
    }
    
    public List<CheckModel> getChecksByOrderWithOrder(OrderModel order) {
        return checkRepository.findByOrderWithOrder(order);
    }
    
    public CheckModel updateCheck(CheckModel check) {
        return checkRepository.save(check);
    }
    
    public void deleteCheck(Long id) {
        checkRepository.deleteById(id);
    }
    
    public boolean isCheckNumberExists(String checkNumber) {
        return checkRepository.findByCheckNumber(checkNumber).isPresent();
    }
}