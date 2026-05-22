package com.lifemate.backend.service;

import com.lifemate.backend.dto.OrderRequest;
import com.lifemate.backend.entity.Order;
import com.lifemate.backend.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public void processOrder(OrderRequest request) {
        Order order = new Order();

        // This relies on orderId being present in the request
        order.setId(request.getOrderId());

        // Ensure parsing doesn't crash if null
        order.setUserId(request.getUserId() != null ? Integer.parseInt(request.getUserId()) : 0);
        order.setTotalAmount(request.getTotalAmount() != null ? Double.parseDouble(request.getTotalAmount()) : 0.0);

        if (request.getItems() != null) {
            order.setTotalItems(request.getItems().size());
        } else {
            order.setTotalItems(0);
        }

        orderRepository.save(order);
    }
}