package models;

public class Account {
    private String accountNumber;
    private String ownerName;
    private double balance;
    private double firstLodgement;
    private double secondLodgement;

    // Constructor
    public Account(String accountNumber, String ownerName, double balance, double firstLodgement, double secondLodgement) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
        this.firstLodgement = firstLodgement;
        this.secondLodgement = secondLodgement;
    }

    // Getters (Required for JSON conversion)
    public String getAccountNumber() { return accountNumber; }
    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }
    public double getFirstLodgement() { return firstLodgement; }
    public double getSecondLodgement() { return secondLodgement; }
}