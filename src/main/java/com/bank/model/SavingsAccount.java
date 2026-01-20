package com.bank.model;

public class SavingsAccount extends Account {
    private static final double MONTHLY_INTEREST_RATE = 0.0005; // 0.05%
    
    // Constructor with 4 parameters
    public SavingsAccount(String accountNumber, Customer customer, 
                          String branch, double initialBalance) {
        super(accountNumber, customer, branch, initialBalance);
    }
    
    @Override
    public boolean withdraw(double amount) {
        System.out.println("Cannot withdraw from Savings Account");
        return false;
    }
    
    @Override
    public double calculateMonthlyInterest() {
        return balance * MONTHLY_INTEREST_RATE;
    }
    
    @Override
    public String getAccountType() {
        return "Savings Account";
    }
}