package com.example.stockflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.stockflow.entity.Inventory;

import java.util.List;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    @Query("""
        SELECT i
        FROM Inventory i
        JOIN FETCH i.product p
        JOIN FETCH i.warehouse w
        JOIN FETCH p.productType pt
        WHERE w.company.id = :companyId
          AND p.company.id = :companyId
          AND p.isActive = true
    """)
    List<Inventory> findAllActiveInventoryByCompanyId(Long companyId);
}