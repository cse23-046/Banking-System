package com.bank.model;

import java.time.LocalDate;

public abstract class Account {
    protected String accountNumber;
    protected double balance;
    protected LocalDate dateOpened;
    protected Customer customer;
    protected String branch;
    
    // Constructor with 4 PARAMETERS
    public Account(String accountNumber, Customer customer, String branch, double initialBalance) {
        this.accountNumber = accountNumber;
        this.customer = customer;
        this.branch = branch;
        this.balance = initialBalance;
        this.dateOpened = LocalDate.now();
    }
    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: BWP " + amount);
        }
    }
    
    public abstract boolean withdraw(double amount);
    public abstract double calculateMonthlyInterest();
    public abstract String getAccountType();
    
    public double getBalance() { return balance; }
    public String getAccountNumber() { return accountNumber; }
    public Customer getCustomer() { return customer; }
}