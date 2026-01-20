package com.bank.dao;

import com.bank.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {
    
    // RECORD A TRANSACTION
    public boolean recordTransaction(int accountId, double amount, String type, String description) {
        String sql = "INSERT INTO transactions (account_id, amount, transaction_type, description) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, accountId);
            pstmt.setDouble(2, amount);
            pstmt.setString(3, type);
            pstmt.setString(4, description);
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // GET TRANSACTION HISTORY FOR ACCOUNT
    public List<String> getTransactionHistory(int accountId) {
        List<String> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE account_id=? ORDER BY transaction_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, accountId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                String transaction = String.format("[%s] %s: $%.2f - %s",
                    rs.getTimestamp("transaction_date"),
                    rs.getString("transaction_type"),
                    rs.getDouble("amount"),
                    rs.getString("description"));
                transactions.add(transaction);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return transactions;
    }
    
    // TRANSFER BETWEEN ACCOUNTS
    public boolean transfer(int fromAccountId, int toAccountId, double amount, String description) {
        String sql1 = "UPDATE accounts SET balance = balance - ? WHERE account_id=? AND balance >= ?";
        String sql2 = "UPDATE accounts SET balance = balance + ? WHERE account_id=?";
        String sql3 = "INSERT INTO transactions (account_id, amount, transaction_type, description, related_account_id) VALUES (?, ?, ?, ?, ?)";
        String sql4 = "INSERT INTO transactions (account_id, amount, transaction_type, description, related_account_id) VALUES (?, ?, ?, ?, ?)";
        
        Connection conn = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false); // Start transaction
            
            // Withdraw from source
            try (PreparedStatement pstmt1 = conn.prepareStatement(sql1)) {
                pstmt1.setDouble(1, amount);
                pstmt1.setInt(2, fromAccountId);
                pstmt1.setDouble(3, amount);
                if (pstmt1.executeUpdate() == 0) {
                    conn.rollback();
                    return false; // Insufficient funds
                }
            }
            
            // Deposit to target
            try (PreparedStatement pstmt2 = conn.prepareStatement(sql2)) {
                pstmt2.setDouble(1, amount);
                pstmt2.setInt(2, toAccountId);
                pstmt2.executeUpdate();
            }
            
            // Record withdrawal transaction
            try (PreparedStatement pstmt3 = conn.prepareStatement(sql3)) {
                pstmt3.setInt(1, fromAccountId);
                pstmt3.setDouble(2, amount);
                pstmt3.setString(3, "TRANSFER_OUT");
                pstmt3.setString(4, description + " -> Account " + toAccountId);
                pstmt3.setInt(5, toAccountId);
                pstmt3.executeUpdate();
            }
            
            // Record deposit transaction
            try (PreparedStatement pstmt4 = conn.prepareStatement(sql4)) {
                pstmt4.setInt(1, toAccountId);
                pstmt4.setDouble(2, amount);
                pstmt4.setString(3, "TRANSFER_IN");
                pstmt4.setString(4, description + " <- Account " + fromAccountId);
                pstmt4.setInt(5, fromAccountId);
                pstmt4.executeUpdate();
            }
            
            conn.commit(); // Commit transaction
            return true;
            
        } catch (SQLException e) {
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (conn != null) conn.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}