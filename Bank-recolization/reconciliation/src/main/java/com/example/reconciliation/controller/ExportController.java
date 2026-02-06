package com.example.reconciliation.controller;

import com.example.reconciliation.entity.Invoice;
import com.example.reconciliation.repository.InvoiceRepository;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.util.List;

@RestController
@RequestMapping("/export")
public class ExportController {

    private final InvoiceRepository invoiceRepo;

    public ExportController(InvoiceRepository invoiceRepo) {
        this.invoiceRepo = invoiceRepo;
    }

    @GetMapping("/reconciliation.csv")
    public void exportCsv(HttpServletResponse response) throws Exception {
        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=reconciliation.csv");

        List<Invoice> invoices = invoiceRepo.findAll();

        PrintWriter writer = response.getWriter();
        writer.println("InvoiceId,Client,Amount,Status,Confidence");

        for (Invoice i : invoices) {
            writer.println(
                    i.getId() + "," +
                            i.getClientName() + "," +
                            i.getAmount() + "," +
                            i.getStatus() + "," +
                            i.getConfidenceScore()
            );
        }

        writer.flush();
    }
}
