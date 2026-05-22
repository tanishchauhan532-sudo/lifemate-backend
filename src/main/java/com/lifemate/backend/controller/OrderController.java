package com.lifemate.backend.controller;

import com.lifemate.backend.dto.OrderRequest;
import com.lifemate.backend.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/create")
    public ResponseEntity<?> createOrder(@RequestBody OrderRequest orderRequest) {
        orderService.processOrder(orderRequest);
        return ResponseEntity.ok("Order placed successfully");
    }

    // NEW: Fetches past orders for the dashboard
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<?>> getOrdersByUser(@PathVariable Integer userId) {
        // TODO: Replace with orderRepository.findByUserId(userId) once Order table is created
        List<?> pastOrders = new ArrayList<>();
        return ResponseEntity.ok(pastOrders);
    }
}