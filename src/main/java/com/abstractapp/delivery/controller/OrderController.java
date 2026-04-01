package com.abstractapp.delivery.controller;

import com.abstractapp.delivery.model.OrderTransaction;
import com.abstractapp.delivery.repository.OrderTransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderTransactionRepository orderTransactionRepository;

    @PostMapping
    public ResponseEntity<?> placeOrder(@RequestBody OrderTransaction order) {
        order.setOrderTime(LocalDateTime.now());
        if (order.getStatus() == null || order.getStatus().isEmpty()) {
            order.setStatus("PAYMENT_PROCESSING");
        }
        OrderTransaction savedOrder = orderTransactionRepository.save(order);
        return ResponseEntity.ok(savedOrder);
    }

    @GetMapping("/user/{userId}")
    public List<OrderTransaction> getUserOrders(@PathVariable Long userId) {
        return orderTransactionRepository.findByUserId(userId);
    }

    @GetMapping
    public List<OrderTransaction> getAllOrders() {
        return orderTransactionRepository.findAll();
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateOrderStatus(@PathVariable Long id, @RequestParam String status) {
        return orderTransactionRepository.findById(id).map(order -> {
            order.setStatus(status);
            return ResponseEntity.ok(orderTransactionRepository.save(order));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
