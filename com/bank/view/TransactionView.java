package com.bank.view;

import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;

public class TransactionView {
    private VBox view;
    private TextField fromAccountField;
    private TextField toAccountField;
    private TextField transferAmountField;
    private TextField descriptionField;
    private Button transferButton;
    private TextField historyAccountField;
    private Button viewHistoryButton;
    private TextArea transactionHistoryArea;
    
    public TransactionView() {
        createView();
    }
    
    private void createView() {
        view = new VBox(15);
        view.setPadding(new Insets(20));
        
        Label title = new Label("Transaction Management");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        // Transfer Section
        Label transferLabel = new Label("Transfer Between Accounts");
        transferLabel.setStyle("-fx-font-weight: bold;");
        
        GridPane transferForm = new GridPane();
        transferForm.setHgap(10);
        transferForm.setVgap(10);
        
        transferForm.add(new Label("From Account ID:"), 0, 0);
        fromAccountField = new TextField();
        fromAccountField.setPromptText("Source account");
        transferForm.add(fromAccountField, 1, 0);
        
        transferForm.add(new Label("To Account ID:"), 0, 1);
        toAccountField = new TextField();
        toAccountField.setPromptText("Destination account");
        transferForm.add(toAccountField, 1, 1);
        
        transferForm.add(new Label("Amount:"), 0, 2);
        transferAmountField = new TextField();
        transferAmountField.setPromptText("Transfer amount");
        transferForm.add(transferAmountField, 1, 2);
        
        transferForm.add(new Label("Description:"), 0, 3);
        descriptionField = new TextField();
        descriptionField.setPromptText("Optional description");
        transferForm.add(descriptionField, 1, 3);
        
        transferButton = new Button("Transfer Funds");
        
        // History Section
        Label historyLabel = new Label("Transaction History");
        historyLabel.setStyle("-fx-font-weight: bold;");
        
        HBox historyBox = new HBox(10);
        historyBox.getChildren().addAll(
            new Label("Account ID:"),
            historyAccountField = new TextField(),
            viewHistoryButton = new Button("View History")
        );
        historyAccountField.setPromptText("Enter account ID");
        
        transactionHistoryArea = new TextArea();
        transactionHistoryArea.setPromptText("Transaction history will appear here");
        transactionHistoryArea.setPrefHeight(250);
        
        view.getChildren().addAll(
            title, transferLabel, transferForm, transferButton,
            new Separator(), historyLabel, historyBox,
            transactionHistoryArea
        );
    }
    
    public VBox getView() { return view; }
    public String getFromAccount() { return fromAccountField.getText(); }
    public String getToAccount() { return toAccountField.getText(); }
    public String getTransferAmount() { return transferAmountField.getText(); }
    public String getDescription() { return descriptionField.getText(); }
    public String getHistoryAccount() { return historyAccountField.getText(); }
    public Button getTransferButton() { return transferButton; }
    public Button getViewHistoryButton() { return viewHistoryButton; }
    public TextArea getTransactionHistoryArea() { return transactionHistoryArea; }
    
    public void clearTransferForm() {
        fromAccountField.clear();
        toAccountField.clear();
        transferAmountField.clear();
        descriptionField.clear();
    }
    
    public void setTransactionHistory(String history) {
        transactionHistoryArea.setText(history);
    }
}