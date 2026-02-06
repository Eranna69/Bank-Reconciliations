package com.example.reconciliation.service;

import com.example.reconciliation.dto.BankTxnCsvRow;
import com.example.reconciliation.dto.InvoiceCsvRow;
import com.example.reconciliation.entity.BankTransaction;
import com.example.reconciliation.entity.Invoice;
import com.example.reconciliation.repository.BankTransactionRepository;
import com.example.reconciliation.repository.InvoiceRepository;
import com.opencsv.bean.CsvToBeanBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class CsvUploadService {

    private final InvoiceRepository invoiceRepository;
    private final BankTransactionRepository bankTransactionRepository;

    public CsvUploadService(InvoiceRepository invoiceRepository,
                            BankTransactionRepository bankTransactionRepository) {
        this.invoiceRepository = invoiceRepository;
        this.bankTransactionRepository = bankTransactionRepository;
    }

    public List<String> uploadInvoices(MultipartFile file) throws Exception {
        List<String> warnings = new ArrayList<>();

        var rows = new CsvToBeanBuilder<InvoiceCsvRow>(
                new InputStreamReader(file.getInputStream()))
                .withType(InvoiceCsvRow.class)
                .withIgnoreLeadingWhiteSpace(true)
                .build()
                .parse();

        for (int i = 0; i < rows.size(); i++) {
            try {
                InvoiceCsvRow row = rows.get(i);

                Invoice invoice = new Invoice();
                invoice.setInvoiceNumber(row.getInvoiceNumber());
                invoice.setClientName(row.getClientName());
                invoice.setAmount(new BigDecimal(row.getAmount()));
                invoice.setInvoiceDate(LocalDate.parse(row.getInvoiceDate()));
                invoice.setStatus("unpaid");
                invoice.setConfidenceScore(0);

                invoiceRepository.save(invoice);
            } catch (Exception e) {
                warnings.add("Invoice row " + (i + 1) + " skipped: " + e.getMessage());
            }
        }

        return warnings;
    }

    public List<String> uploadBankTransactions(MultipartFile file) throws Exception {
        List<String> warnings = new ArrayList<>();

        var rows = new CsvToBeanBuilder<BankTxnCsvRow>(
                new InputStreamReader(file.getInputStream()))
                .withType(BankTxnCsvRow.class)
                .withIgnoreLeadingWhiteSpace(true)
                .build()
                .parse();

        for (int i = 0; i < rows.size(); i++) {
            try {
                BankTxnCsvRow row = rows.get(i);

                BankTransaction txn = new BankTransaction();
                txn.setTransactionReference(row.getTransactionReference());
                txn.setDescription(row.getDescription());
                txn.setAmount(new BigDecimal(row.getAmount()));
                txn.setTransactionDate(LocalDate.parse(row.getTransactionDate()));
                txn.setType(row.getType());
                txn.setStatus("unmatched");

                bankTransactionRepository.save(txn);
            } catch (Exception e) {
                warnings.add("Txn row " + (i + 1) + " skipped: " + e.getMessage());
            }
        }

        return warnings;
    }
}
