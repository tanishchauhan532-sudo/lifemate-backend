package com.lifemate.backend.service;

import com.lifemate.backend.dto.ProductDTO;
import com.lifemate.backend.entity.Product;
import com.lifemate.backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<ProductDTO> getAllProducts() {
        // Fetch all products from MySQL and convert them into our safe DTOs
        List<Product> products = productRepository.findAll();

        return products.stream()
                .map(product -> new ProductDTO(product))
                .collect(Collectors.toList());
    }

    public List<ProductDTO> getProductsByCategory(Integer categoryId) {
        List<Product> products = productRepository.findByCategoryId(categoryId);

        return products.stream()
                .map(product -> new ProductDTO(product))
                .collect(Collectors.toList());
    }
}