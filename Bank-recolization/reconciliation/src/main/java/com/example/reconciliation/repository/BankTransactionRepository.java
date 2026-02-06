package com.example.reconciliation.repository;

import com.example.reconciliation.entity.BankTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;


public interface BankTransactionRepository extends JpaRepository<BankTransaction, Long> {
    long countByStatus(String status);

    Optional<BankTransaction> findByTransactionReferenceAndAmountAndTransactionDate(
            String transactionReference, BigDecimal amount, LocalDate transactionDate);

}
