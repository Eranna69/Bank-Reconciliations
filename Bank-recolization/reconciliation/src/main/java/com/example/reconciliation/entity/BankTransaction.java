package com.example.reconciliation.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "bank_transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BankTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String transactionReference;

    private String description;

    private BigDecimal amount;

    private LocalDate transactionDate;

    private String type; // incoming / outgoing

    private String status; // matched, partially_matched, unmatched
}
