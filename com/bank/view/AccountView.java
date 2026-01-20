package com.bank.view;

import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;

public class AccountView {
    private VBox view;
    private TextField customerIdField;
    private TextField accountNumberField;
    private ComboBox<String> accountTypeCombo;
    private TextField balanceField;
    private Button createAccountButton;
    private TextField depositField;
    private Button depositButton;
    private TextField withdrawField;
    private Button withdrawButton;
    private TextArea accountInfoArea;
    
    public AccountView() {
        createView();
    }
    
    private void createView() {
        view = new VBox(15);
        view.setPadding(new Insets(20));
        
        Label title = new Label("Account Management");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        // Create Account Section
        Label createLabel = new Label("Create New Account");
        createLabel.setStyle("-fx-font-weight: bold;");
        
        GridPane createForm = new GridPane();
        createForm.setHgap(10);
        createForm.setVgap(10);
        
        createForm.add(new Label("Customer ID:"), 0, 0);
        customerIdField = new TextField();
        customerIdField.setPromptText("Enter customer ID");
        createForm.add(customerIdField, 1, 0);
        
        createForm.add(new Label("Account Number:"), 0, 1);
        accountNumberField = new TextField();
        accountNumberField.setPromptText("Enter account number");
        createForm.add(accountNumberField, 1, 1);
        
        createForm.add(new Label("Account Type:"), 0, 2);
        accountTypeCombo = new ComboBox<>();
        accountTypeCombo.getItems().addAll("SAVINGS", "CHECKING", "INVESTMENT");
        accountTypeCombo.setValue("SAVINGS");
        createForm.add(accountTypeCombo, 1, 2);
        
        createForm.add(new Label("Initial Balance:"), 0, 3);
        balanceField = new TextField();
        balanceField.setPromptText("0.00");
        createForm.add(balanceField, 1, 3);
        
        createAccountButton = new Button("Create Account");
        
        // Transactions Section
        Label transLabel = new Label("Transactions");
        transLabel.setStyle("-fx-font-weight: bold;");
        
        HBox depositBox = new HBox(10);
        depositBox.getChildren().addAll(new Label("Deposit Amount:"), depositField = new TextField());
        depositField.setPromptText("Amount");
        depositButton = new Button("Deposit");
        
        HBox withdrawBox = new HBox(10);
        withdrawBox.getChildren().addAll(new Label("Withdraw Amount:"), withdrawField = new TextField());
        withdrawField.setPromptText("Amount");
        withdrawButton = new Button("Withdraw");
        
        // Account Info
        accountInfoArea = new TextArea();
        accountInfoArea.setPromptText("Account information will appear here");
        accountInfoArea.setPrefHeight(150);
        
        view.getChildren().addAll(
            title, createLabel, createForm, createAccountButton,
            new Separator(), transLabel, depositBox, depositButton,
            withdrawBox, withdrawButton, new Separator(),
            accountInfoArea
        );
    }
    
    public VBox getView() { return view; }
    public String getCustomerId() { return customerIdField.getText(); }
    public String getAccountNumber() { return accountNumberField.getText(); }
    public String getAccountType() { return accountTypeCombo.getValue(); }
    public String getBalance() { return balanceField.getText(); }
    public String getDepositAmount() { return depositField.getText(); }
    public String getWithdrawAmount() { return withdrawField.getText(); }
    public Button getCreateAccountButton() { return createAccountButton; }
    public Button getDepositButton() { return depositButton; }
    public Button getWithdrawButton() { return withdrawButton; }
    public TextArea getAccountInfoArea() { return accountInfoArea; }
    
    public void clearCreateForm() {
        customerIdField.clear();
        accountNumberField.clear();
        balanceField.clear();
    }
    
    public void clearTransactionFields() {
        depositField.clear();
        withdrawField.clear();
    }
}