package org.example;
public class BankAccount {

    private String accountNumber;
    private String customerName;
    private double balance;

    private static final String BANK_NAME = "Global Trust Bank";

    public BankAccount(String accountNumber, String customerName, double balance) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public static void displayBankName() {
        System.out.println("Bank Name: " + BANK_NAME);
    }
}