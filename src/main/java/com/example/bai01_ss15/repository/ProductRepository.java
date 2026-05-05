package com.example.bai01_ss15.repository;

import com.example.bai01_ss15.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Dung nghiep vu: loc theo danh muc, gia <= maxPrice, va con hang.
    List<Product> findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(String category, Double maxPrice, Integer stockQuantity);
}

