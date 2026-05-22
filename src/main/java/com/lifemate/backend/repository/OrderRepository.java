package com.lifemate.backend.repository;

import com.lifemate.backend.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, String> {
    List<Order> findByUserIdOrderByOrderDateDesc(Integer userId);
}