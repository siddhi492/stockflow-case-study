package com.example.stockflow.controller;


import org.springframework.web.bind.annotation.*;

import com.example.stockflow.dto.LowStockAlertResponse;
import com.example.stockflow.service.LowStockAlertService;

@RestController
@RequestMapping("/api/companies")
public class LowStockAlertController {

    private final LowStockAlertService lowStockAlertService;

    public LowStockAlertController(LowStockAlertService lowStockAlertService) {
        this.lowStockAlertService = lowStockAlertService;
    }

    @GetMapping("/{companyId}/alerts/low-stock")
    public LowStockAlertResponse getLowStockAlerts(@PathVariable Long companyId) {
        return lowStockAlertService.getLowStockAlerts(companyId);
    }
}