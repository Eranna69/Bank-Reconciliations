package com.example.reconciliation.service;

import com.example.reconciliation.dto.DashboardMetrics;
import com.example.reconciliation.entity.BankTransaction;
import com.example.reconciliation.entity.Invoice;
import com.example.reconciliation.repository.BankTransactionRepository;
import com.example.reconciliation.repository.InvoiceRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class DashboardService {

    private final InvoiceRepository invoiceRepository;
    private final BankTransactionRepository bankTransactionRepository;

    public DashboardService(InvoiceRepository invoiceRepository,
                            BankTransactionRepository bankTransactionRepository) {
        this.invoiceRepository = invoiceRepository;
        this.bankTransactionRepository = bankTransactionRepository;
    }

    public DashboardMetrics getMetrics() {

        long totalInvoices = invoiceRepository.count();
        long totalTxns = bankTransactionRepository.count();

        long matchedInvoices = invoiceRepository.countByStatus("paid");
        long matchedTxns = bankTransactionRepository.countByStatus("matched");

        double matchedPercentByCount =
                totalInvoices == 0 ? 0 : (matchedInvoices * 100.0) / totalInvoices;

        BigDecimal totalOutstanding = invoiceRepository.findAll().stream()
                .filter(i -> "unpaid".equals(i.getStatus()) || "partially_paid".equals(i.getStatus()))
                .map(Invoice::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalOverpaidCredits = invoiceRepository.findAll().stream()
                .filter(i -> "overpaid".equals(i.getStatus()))
                .map(Invoice::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new DashboardMetrics(
                totalInvoices,
                totalTxns,
                matchedPercentByCount,
                BigDecimal.ZERO,
                totalOutstanding,
                totalOverpaidCredits
        );
    }

    public List<Invoice> getInvoices(String status) {
        if (status == null || status.isEmpty()) {
            return invoiceRepository.findAll();
        }
        return invoiceRepository.findAll().stream()
                .filter(i -> status.equals(i.getStatus()))
                .toList();
    }

    public List<BankTransaction> getTransactions(String status) {
        if (status == null || status.isEmpty()) {
            return bankTransactionRepository.findAll();
        }
        return bankTransactionRepository.findAll().stream()
                .filter(t -> status.equals(t.getStatus()))
                .toList();
    }
}
