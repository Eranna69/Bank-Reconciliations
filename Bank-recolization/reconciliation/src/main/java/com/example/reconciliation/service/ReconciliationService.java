package com.example.reconciliation.service;

import com.example.reconciliation.entity.BankTransaction;
import com.example.reconciliation.entity.Invoice;
import com.example.reconciliation.repository.BankTransactionRepository;
import com.example.reconciliation.repository.InvoiceRepository;
import com.example.reconciliation.util.StringSimilarity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class ReconciliationService {

    private final InvoiceRepository invoiceRepository;
    private final BankTransactionRepository bankTransactionRepository;

    public ReconciliationService(InvoiceRepository invoiceRepository,
                                 BankTransactionRepository bankTransactionRepository) {
        this.invoiceRepository = invoiceRepository;
        this.bankTransactionRepository = bankTransactionRepository;
    }

    public String reconcileAll() {

        List<Invoice> invoices = invoiceRepository.findAll();
        List<BankTransaction> txns = bankTransactionRepository.findAll();

        for (Invoice invoice : invoices) {

            BigDecimal totalPaid = BigDecimal.ZERO;

            for (BankTransaction txn : txns) {

                if ("matched".equals(txn.getStatus())) continue;
                if ("outgoing".equals(txn.getType())) continue;

                // 1️⃣ Exact Match
                if (txn.getTransactionReference() != null &&
                        txn.getTransactionReference().equals(invoice.getInvoiceNumber()) &&
                        txn.getAmount().compareTo(invoice.getAmount()) == 0 &&
                        txn.getTransactionDate().equals(invoice.getInvoiceDate())) {

                    invoice.setStatus("paid");
                    invoice.setConfidenceScore(100);
                    txn.setStatus("matched");

                    invoiceRepository.save(invoice);
                    bankTransactionRepository.save(txn);
                    break;
                }

                // 2️⃣ Fuzzy Match
                int similarity = StringSimilarity.similarity(txn.getDescription(), invoice.getClientName());
                long daysDiff = Math.abs(ChronoUnit.DAYS.between(
                        txn.getTransactionDate(), invoice.getInvoiceDate()));

                if (similarity > 85 &&
                        txn.getAmount().compareTo(invoice.getAmount()) == 0 &&
                        daysDiff <= 2) {

                    invoice.setStatus("paid");
                    invoice.setConfidenceScore(80);
                    txn.setStatus("matched");

                    invoiceRepository.save(invoice);
                    bankTransactionRepository.save(txn);
                    break;
                }

                // 3️⃣ Partial Payment
                if (txn.getAmount().compareTo(invoice.getAmount()) < 0) {
                    totalPaid = totalPaid.add(txn.getAmount());
                    txn.setStatus("partially_matched");
                    bankTransactionRepository.save(txn);
                }
            }

            // After scanning all txns for this invoice
            if (totalPaid.compareTo(BigDecimal.ZERO) > 0 &&
                    totalPaid.compareTo(invoice.getAmount()) < 0) {

                invoice.setStatus("partially_paid");
                invoice.setConfidenceScore(85);
                invoiceRepository.save(invoice);

            } else if (totalPaid.compareTo(invoice.getAmount()) > 0) {

                invoice.setStatus("overpaid");
                invoice.setConfidenceScore(80);
                invoiceRepository.save(invoice);

            } else if (totalPaid.compareTo(BigDecimal.ZERO) == 0 &&
                    !"paid".equals(invoice.getStatus())) {

                invoice.setStatus("unpaid");
                invoice.setConfidenceScore(0);
                invoiceRepository.save(invoice);
            }
        }

        return "Reconciliation completed";
    }
}
