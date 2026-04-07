package com.example.stockflow.dto;

public class LowStockAlertDto {

    private Long productId;
    private String productName;
    private String sku;
    private Long warehouseId;
    private String warehouseName;
    private Integer currentStock;
    private Integer threshold;
    private Integer daysUntilStockout;
    private SupplierDto supplier;

    public LowStockAlertDto(Long productId, String productName, String sku,
                            Long warehouseId, String warehouseName,
                            Integer currentStock, Integer threshold,
                            Integer daysUntilStockout, SupplierDto supplier) {
        this.productId = productId;
        this.productName = productName;
        this.sku = sku;
        this.warehouseId = warehouseId;
        this.warehouseName = warehouseName;
        this.currentStock = currentStock;
        this.threshold = threshold;
        this.daysUntilStockout = daysUntilStockout;
        this.supplier = supplier;
    }

    public Long getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getSku() {
        return sku;
    }

    public Long getWarehouseId() {
        return warehouseId;
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public Integer getCurrentStock() {
        return currentStock;
    }

    public Integer getThreshold() {
        return threshold;
    }

    public Integer getDaysUntilStockout() {
        return daysUntilStockout;
    }

    public SupplierDto getSupplier() {
        return supplier;
    }
}