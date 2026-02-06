package com.example.reconciliation.repository;

import com.example.reconciliation.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;




public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    long countByStatus(String status);

    Optional<Invoice> findByInvoiceNumberAndAmountAndInvoiceDate(
            String invoiceNumber, BigDecimal amount, LocalDate invoiceDate);

}

