package com.example.reconciliation.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class DashboardMetrics {

    private long totalInvoices;
    private long totalTransactions;
    private double matchedPercentByCount;
    private BigDecimal matchedPercentByAmount;
    private BigDecimal totalOutstanding;
    private BigDecimal totalOverpaidCredits;
}

