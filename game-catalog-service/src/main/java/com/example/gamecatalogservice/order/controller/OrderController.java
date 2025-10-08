package com.example.gamecatalogservice.order.controller;

import com.example.gamecatalogservice.game_catalog.games.model.GamesModel;
import com.example.gamecatalogservice.game_catalog.games.service.GamesService;
import com.example.gamecatalogservice.order.model.OrderRequest;
import com.example.gamecatalogservice.order.model.PaymentMethod;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/order")
public class OrderController {
    
    @Autowired
    private GamesService gamesService;
    
    /**
     * Страница оформления заказа
     */
    @GetMapping("/checkout/{gameId}")
    public String checkout(@PathVariable Long gameId, Model model) {
        Optional<GamesModel> game = gamesService.getGameById(gameId);
        if (game.isPresent()) {
            model.addAttribute("game", game.get());
            model.addAttribute("orderRequest", new OrderRequest());
            model.addAttribute("paymentMethods", getPaymentMethods());
            return "order/checkout";
        } else {
            return "redirect:/";
        }
    }
    
    /**
     * Обработка оформления заказа
     */
    @PostMapping("/process")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> processOrder(@Valid @ModelAttribute OrderRequest orderRequest, 
                                                           BindingResult bindingResult) {
        Map<String, Object> response = new HashMap<>();
        
        if (bindingResult.hasErrors()) {
            response.put("success", false);
            response.put("message", "Пожалуйста, заполните все обязательные поля");
            return ResponseEntity.badRequest().body(response);
        }
        
        // Имитируем успешное оформление заказа
        response.put("success", true);
        response.put("message", "Заказ успешно оформлен! Мы свяжемся с вами в ближайшее время.");
        response.put("orderNumber", "ORD-" + System.currentTimeMillis());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Получение доступных способов оплаты
     */
    private List<PaymentMethod> getPaymentMethods() {
        return Arrays.asList(
            new PaymentMethod("card", "Банковская карта", "Visa, MasterCard, МИР"),
            new PaymentMethod("paypal", "PayPal", "Быстрая и безопасная оплата"),
            new PaymentMethod("qiwi", "QIWI", "Пополнение через QIWI кошелек"),
            new PaymentMethod("yandex", "Яндекс.Деньги", "Оплата через Яндекс.Деньги")
        );
    }
}
