package com.bank.dao;

import com.bank.util.DatabaseConnection;
import java.sql.*;

public class AccountDAO {
    
    // CREATE ACCOUNT
    public boolean createAccount(int customerId, String accountNumber, String accountType, double balance) {
        String sql = "INSERT INTO accounts (customer_id, account_number, account_type, balance) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, customerId);
            pstmt.setString(2, accountNumber);
            pstmt.setString(3, accountType);
            pstmt.setDouble(4, balance);
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // GET ACCOUNT BALANCE
    public double getBalance(int accountId) {
        String sql = "SELECT balance FROM accounts WHERE account_id=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, accountId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getDouble("balance");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return -1; // Error indicator
    }
    
    // DEPOSIT
    public boolean deposit(int accountId, double amount) {
        String sql = "UPDATE accounts SET balance = balance + ? WHERE account_id=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDouble(1, amount);
            pstmt.setInt(2, accountId);
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // WITHDRAW
    public boolean withdraw(int accountId, double amount) {
        String sql = "UPDATE accounts SET balance = balance - ? WHERE account_id=? AND balance >= ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDouble(1, amount);
            pstmt.setInt(2, accountId);
            pstmt.setDouble(3, amount);
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // GET ALL ACCOUNTS FOR A CUSTOMER
    public String getCustomerAccounts(int customerId) {
        StringBuilder accounts = new StringBuilder();
        String sql = "SELECT account_id, account_number, account_type, balance FROM accounts WHERE customer_id=?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, customerId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                accounts.append(String.format("Account #%s (%s): $%.2f\n",
                    rs.getString("account_number"),
                    rs.getString("account_type"),
                    rs.getDouble("balance")));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return accounts.toString();
    }
}