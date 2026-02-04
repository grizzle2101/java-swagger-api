package com.example.demo.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public record AccountRequest(
    String accountNumber,
    String ownerName,
    String iban,
    String address,
    String sortCode,
    Double amountOwed
) {
    // This explicit constructor tells Jackson EXACTLY how to map the JSON
    @JsonCreator
    public AccountRequest(
        @JsonProperty("accountNumber") String accountNumber,
        @JsonProperty("ownerName") String ownerName,
        @JsonProperty("iban") String iban,
        @JsonProperty("address") String address,
        @JsonProperty("sortCode") String sortCode,
        @JsonProperty("amountOwed") Double amountOwed
    ) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.iban = iban;
        this.address = address;
        this.sortCode = sortCode;
        this.amountOwed = amountOwed;
    }
}