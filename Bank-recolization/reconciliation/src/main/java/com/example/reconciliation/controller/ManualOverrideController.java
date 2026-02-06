package com.example.reconciliation.controller;

import com.example.reconciliation.entity.AuditLog;
import com.example.reconciliation.entity.BankTransaction;
import com.example.reconciliation.entity.Invoice;
import com.example.reconciliation.repository.AuditLogRepository;
import com.example.reconciliation.repository.BankTransactionRepository;
import com.example.reconciliation.repository.InvoiceRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/override")
public class ManualOverrideController {

    private final InvoiceRepository invoiceRepo;
    private final BankTransactionRepository txnRepo;
    private final AuditLogRepository auditRepo;

    public ManualOverrideController(InvoiceRepository invoiceRepo,
                                    BankTransactionRepository txnRepo,
                                    AuditLogRepository auditRepo) {
        this.invoiceRepo = invoiceRepo;
        this.txnRepo = txnRepo;
        this.auditRepo = auditRepo;
    }

    @PostMapping("/link")
    public String linkManually(@RequestParam Long invoiceId, @RequestParam Long txnId) {

        Invoice invoice = invoiceRepo.findById(invoiceId).orElseThrow();
        BankTransaction txn = txnRepo.findById(txnId).orElseThrow();

        String before = invoice.getStatus();

        invoice.setStatus("paid");
        txn.setStatus("matched");

        invoiceRepo.save(invoice);
        txnRepo.save(txn);

        AuditLog log = new AuditLog();
        log.setAction("LINK");
        log.setEntityType("INVOICE+TRANSACTION");
        log.setEntityId(invoiceId);
        log.setChangedBy("admin");
        log.setChangedAt(LocalDateTime.now());
        log.setNote("Status changed from " + before + " to paid/matched");

        auditRepo.save(log);

        return "Manually linked & logged";
    }
}
