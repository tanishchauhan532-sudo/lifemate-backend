package com.lifemate.backend.repository;

import com.lifemate.backend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
    // Custom method to fetch all products within a specific category ID
    List<Product> findByCategoryId(Integer categoryId);
}