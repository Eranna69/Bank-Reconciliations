package com.example.reconciliation.controller;

import com.example.reconciliation.dto.DashboardMetrics;
import com.example.reconciliation.entity.BankTransaction;
import com.example.reconciliation.entity.Invoice;
import com.example.reconciliation.service.DashboardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/metrics")
    public DashboardMetrics getMetrics() {
        return dashboardService.getMetrics();
    }

    @GetMapping("/invoices")
    public List<Invoice> getInvoices(@RequestParam(required = false) String status) {
        return dashboardService.getInvoices(status);
    }

    @GetMapping("/transactions")
    public List<BankTransaction> getTransactions(@RequestParam(required = false) String status) {
        return dashboardService.getTransactions(status);
    }
}
