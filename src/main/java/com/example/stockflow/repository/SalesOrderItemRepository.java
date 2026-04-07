package com.example.stockflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.stockflow.entity.SalesOrderItem;

import java.time.LocalDateTime;

public interface SalesOrderItemRepository extends JpaRepository<SalesOrderItem, Long> {

    @Query("""
        SELECT COALESCE(SUM(soi.quantity), 0)
        FROM SalesOrderItem soi
        WHERE soi.product.id = :productId
          AND soi.salesOrder.company.id = :companyId
          AND soi.salesOrder.orderedAt >= :fromDate
    """)
    Integer sumSoldQuantityForProductSince(Long companyId, Long productId, LocalDateTime fromDate);
}