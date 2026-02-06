package com.example.reconciliation.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String entityType;

    private Long entityId;

    private String action; // LINK, UNLINK, OVERRIDE

    private String changedBy;

    private LocalDateTime changedAt;

    @Column(columnDefinition = "TEXT")
    private String note;
}
