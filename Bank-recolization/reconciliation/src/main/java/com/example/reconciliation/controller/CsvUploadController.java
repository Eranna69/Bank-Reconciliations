package com.example.reconciliation.controller;

import com.example.reconciliation.service.CsvUploadService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/upload")
public class CsvUploadController {

    private final CsvUploadService csvUploadService;

    public CsvUploadController(CsvUploadService csvUploadService) {
        this.csvUploadService = csvUploadService;
    }

    @PostMapping(value = "/invoices", consumes = "multipart/form-data")
    public List<String> uploadInvoices(@RequestPart("file") MultipartFile file) throws Exception {
        return csvUploadService.uploadInvoices(file);
    }


    @PostMapping(value = "/transactions", consumes = "multipart/form-data")
    public List<String> uploadTransactions(@RequestPart("file") MultipartFile file) throws Exception {
        return csvUploadService.uploadBankTransactions(file);
    }

}
