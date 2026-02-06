package com.example.reconciliation.dto;

import com.opencsv.bean.CsvBindByName;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BankTxnCsvRow {

    @CsvBindByName(column = "transaction_reference")
    private String transactionReference;

    @CsvBindByName(column = "description")
    private String description;

    @CsvBindByName(column = "amount")
    private String amount;

    @CsvBindByName(column = "transaction_date")
    private String transactionDate;

    @CsvBindByName(column = "type")
    private String type; // incoming / outgoing
}
