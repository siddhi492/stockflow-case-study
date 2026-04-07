package com.example.stockflow.service;


import org.springframework.stereotype.Service;

import com.example.stockflow.dto.LowStockAlertDto;
import com.example.stockflow.dto.LowStockAlertResponse;
import com.example.stockflow.dto.SupplierDto;
import com.example.stockflow.entity.Inventory;
import com.example.stockflow.entity.Product;
import com.example.stockflow.entity.SupplierProduct;
import com.example.stockflow.entity.Warehouse;
import com.example.stockflow.repository.CompanyRepository;
import com.example.stockflow.repository.InventoryRepository;
import com.example.stockflow.repository.SalesOrderItemRepository;
import com.example.stockflow.repository.SupplierProductRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class LowStockAlertService {

    private final CompanyRepository companyRepository;
    private final InventoryRepository inventoryRepository;
    private final SalesOrderItemRepository salesOrderItemRepository;
    private final SupplierProductRepository supplierProductRepository;

    public LowStockAlertService(CompanyRepository companyRepository,
                                InventoryRepository inventoryRepository,
                                SalesOrderItemRepository salesOrderItemRepository,
                                SupplierProductRepository supplierProductRepository) {
        this.companyRepository = companyRepository;
        this.inventoryRepository = inventoryRepository;
        this.salesOrderItemRepository = salesOrderItemRepository;
        this.supplierProductRepository = supplierProductRepository;
    }

    public LowStockAlertResponse getLowStockAlerts(Long companyId) {

        if (!companyRepository.existsById(companyId)) {
            throw new RuntimeException("Company not found");
        }

        List<Inventory> inventoryList = inventoryRepository.findAllActiveInventoryByCompanyId(companyId);
        List<LowStockAlertDto> alerts = new ArrayList<>();

        LocalDateTime fromDate = LocalDateTime.now().minusDays(30);

        for (Inventory inventory : inventoryList) {
            Product product = inventory.getProduct();
            Warehouse warehouse = inventory.getWarehouse();

            if (product.getProductType() == null) {
                continue;
            }

            int threshold = product.getProductType().getLowStockThreshold();
            int currentStock = inventory.getQuantity();

            if (currentStock < threshold) {
                Integer soldLast30Days = salesOrderItemRepository
                        .sumSoldQuantityForProductSince(companyId, product.getId(), fromDate);

                if (soldLast30Days != null && soldLast30Days > 0) {
                    int avgDailySales = soldLast30Days / 30;
                    Integer daysUntilStockout = null;

                    if (avgDailySales > 0) {
                        daysUntilStockout = currentStock / avgDailySales;
                    }

                    SupplierDto supplierDto = null;
                    Optional<SupplierProduct> supplierProductOpt =
                            supplierProductRepository.findFirstByProductIdAndIsPrimaryTrue(product.getId());

                    if (supplierProductOpt.isPresent()) {
                        SupplierProduct sp = supplierProductOpt.get();
                        supplierDto = new SupplierDto(
                                sp.getSupplier().getId(),
                                sp.getSupplier().getName(),
                                sp.getSupplier().getContactEmail()
                        );
                    }

                    LowStockAlertDto alert = new LowStockAlertDto(
                            product.getId(),
                            product.getName(),
                            product.getSku(),
                            warehouse.getId(),
                            warehouse.getName(),
                            currentStock,
                            threshold,
                            daysUntilStockout,
                            supplierDto
                    );

                    alerts.add(alert);
                }
            }
        }

        return new LowStockAlertResponse(alerts);
    }
}