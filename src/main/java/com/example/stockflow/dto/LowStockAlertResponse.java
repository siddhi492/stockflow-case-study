package com.example.stockflow.dto;

import java.util.List;

public class LowStockAlertResponse {

    private List<LowStockAlertDto> alerts;
    private int totalAlerts;

    public LowStockAlertResponse(List<LowStockAlertDto> alerts) {
        this.alerts = alerts;
        this.totalAlerts = alerts.size();
    }

    public List<LowStockAlertDto> getAlerts() {
        return alerts;
    }

    public int getTotalAlerts() {
        return totalAlerts;
    }
}