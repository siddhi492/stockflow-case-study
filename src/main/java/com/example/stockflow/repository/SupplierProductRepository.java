package com.example.stockflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockflow.entity.SupplierProduct;

import java.util.Optional;

public interface SupplierProductRepository extends JpaRepository<SupplierProduct, Long> {

    Optional<SupplierProduct> findFirstByProductIdAndIsPrimaryTrue(Long productId);
}
