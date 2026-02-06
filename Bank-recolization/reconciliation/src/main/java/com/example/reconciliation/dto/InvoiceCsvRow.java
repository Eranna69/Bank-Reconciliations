package com.example.reconciliation.dto;

import com.opencsv.bean.CsvBindByName;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InvoiceCsvRow {

    @CsvBindByName(column = "invoice_number")
    private String invoiceNumber;

    @CsvBindByName(column = "client_name")
    private String clientName;

    @CsvBindByName(column = "amount")
    private String amount;

    @CsvBindByName(column = "invoice_date")
    private String invoiceDate;
}
