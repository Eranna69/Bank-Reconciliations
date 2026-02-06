package com.example.reconciliation.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "invoices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String invoiceNumber;

    private String clientName;

    private BigDecimal amount;

    private LocalDate invoiceDate;

    private String status; // paid, partially_paid, unpaid, overpaid

    private Integer confidenceScore;
}
