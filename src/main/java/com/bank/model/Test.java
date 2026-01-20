package com.bank.model;

public class Test {
    public static void main(String[] args) {
        System.out.println("=== BANKING SYSTEM DEMO ===\n");
        
        // Create customer with 6 parameters
        Customer customer = new Customer("C001", "John", "Doe", 
                                       "Gaborone", "71111111", "john@email.com");
        System.out.println("Customer: " + customer.getFullName());
        
        // Create accounts with 4 parameters each
        System.out.println("\n--- Creating Accounts ---");
        SavingsAccount savings = new SavingsAccount("SAV001", customer, "Main Branch", 1000);
        System.out.println("✓ Savings Account created");
        
        InvestmentAccount investment = new InvestmentAccount("INV001", customer, "Main Branch", 600);
        System.out.println("✓ Investment Account created");
        
        ChequeAccount cheque = new ChequeAccount("CHQ001", customer, "Main Branch", 2000);
        System.out.println("✓ Cheque Account created");
        
        // Test deposits
        System.out.println("\n--- Testing Deposits ---");
        savings.deposit(500);
        investment.deposit(400);
        cheque.deposit(1000);
        
        // Test withdrawals
        System.out.println("\n--- Testing Withdrawals ---");
        savings.withdraw(200);
        investment.withdraw(300);
        cheque.withdraw(500);
        
        // Show results
        System.out.println("\n--- Final Balances ---");
        System.out.println("Savings: BWP " + savings.getBalance());
        System.out.println("Investment: BWP " + investment.getBalance());
        System.out.println("Cheque: BWP " + cheque.getBalance());
        
        System.out.println("\n=== DEMO COMPLETE ===");
    }
}