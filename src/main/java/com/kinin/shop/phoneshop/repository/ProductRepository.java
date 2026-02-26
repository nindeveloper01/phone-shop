package com.kinin.shop.phoneshop.repository;

import com.kinin.shop.phoneshop.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findByModelIdAndColorId(Long modelId, Long colorId);
}
