package com.example.productmanagement.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;

import com.example.productmanagement.entity.Product;

public interface ProductService {
    List<Product> getAllProducts();
    List<Product> getAllProducts(Sort sort);
    Optional<Product> getProductById(Long id);
    Product saveProduct(Product product);
    void deleteProduct(Long id);
    
    // Advanced Features
    List<Product> getAdvancedSearch(String name, String category, BigDecimal minPrice, BigDecimal maxPrice);
    List<String> getAllCategories();
}