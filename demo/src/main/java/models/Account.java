package models;

public class Account {

    private String accountNumber;
    private String ownerName;
    private String iban;
    private String address;
    private String sortCode;
    private double amountOwed;

    // Constructor
    public Account(String accountNumber, String ownerName, String iban, String sortCode, String address,
            double amountOwed) {

        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.iban = iban;
        this.sortCode = sortCode;
        this.address = address;
        this.amountOwed = amountOwed;
    }

    // Getters (Required for JSON conversion)
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getIban() {
        return iban;
    }

    public String getSortCode() {
        return sortCode;
    }

    public String getAddress() {
        return address;
    }

    public double getAmountOwed() {
        return amountOwed;
    }
}