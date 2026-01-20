package com.bank;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class BankingApp extends Application {
    
    private Stage primaryStage;
    private BorderPane rootLayout;
    
    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("Banking System");
        
        initRootLayout();
        showLoginScreen();
    }
    
    // Initialize root layout
    private void initRootLayout() {
        rootLayout = new BorderPane();
        Scene scene = new Scene(rootLayout, 900, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    // Show login screen
    private void showLoginScreen() {
        VBox loginPane = new VBox(20);
        loginPane.setPadding(new Insets(50));
        loginPane.setAlignment(javafx.geometry.Pos.CENTER);
        
        Label title = new Label("Banking System Login");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        
        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setMaxWidth(250);
        
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(250);
        
        Button loginButton = new Button("Login");
        loginButton.setStyle("-fx-font-size: 14px; -fx-padding: 10 20;");
        loginButton.setOnAction(e -> {
            // For now, just show dashboard
            showDashboard();
        });
        
        loginPane.getChildren().addAll(title, usernameField, passwordField, loginButton);
        rootLayout.setCenter(loginPane);
    }
    
    // Show main dashboard
    private void showDashboard() {
        VBox dashboard = new VBox(10);
        dashboard.setPadding(new Insets(20));
        
        // Menu bar
        HBox menuBar = new HBox(10);
        Button customersBtn = new Button("Customers");
        Button accountsBtn = new Button("Accounts");
        Button transactionsBtn = new Button("Transactions");
        Button logoutBtn = new Button("Logout");
        
        customersBtn.setOnAction(e -> showCustomerManagement());
        accountsBtn.setOnAction(e -> showAccountManagement());
        transactionsBtn.setOnAction(e -> showTransactionHistory());
        logoutBtn.setOnAction(e -> showLoginScreen());
        
        menuBar.getChildren().addAll(customersBtn, accountsBtn, transactionsBtn, logoutBtn);
        
        // Content area
        StackPane content = new StackPane();
        content.getChildren().add(new Label("Welcome to Banking System!"));
        
        dashboard.getChildren().addAll(menuBar, new Separator(), content);
        rootLayout.setCenter(dashboard);
    }
    
    // Customer management screen
    private void showCustomerManagement() {
        VBox customerPane = new VBox(10);
        customerPane.setPadding(new Insets(20));
        
        Label title = new Label("Customer Management");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        // Form
        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        
        form.add(new Label("First Name:"), 0, 0);
        TextField firstName = new TextField();
        form.add(firstName, 1, 0);
        
        form.add(new Label("Last Name:"), 0, 1);
        TextField lastName = new TextField();
        form.add(lastName, 1, 1);
        
        form.add(new Label("Email:"), 0, 2);
        TextField email = new TextField();
        form.add(email, 1, 2);
        
        form.add(new Label("Phone:"), 0, 3);
        TextField phone = new TextField();
        form.add(phone, 1, 3);
        
        Button addBtn = new Button("Add Customer");
        addBtn.setOnAction(e -> {
            // Will connect to CustomerDAO later
            System.out.println("Adding customer: " + firstName.getText());
        });
        
        // Customer list
        TextArea customerList = new TextArea();
        customerList.setPrefHeight(300);
        customerList.setText("Customer list will appear here...");
        
        customerPane.getChildren().addAll(title, form, addBtn, new Separator(), customerList);
        
        // Replace content
        ((VBox) rootLayout.getCenter()).getChildren().set(2, customerPane);
    }
    
    // Account management screen
    private void showAccountManagement() {
        VBox accountPane = new VBox(10);
        accountPane.setPadding(new Insets(20));
        
        Label title = new Label("Account Management");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        accountPane.getChildren().addAll(title, new Label("Account features coming soon..."));
        
        ((VBox) rootLayout.getCenter()).getChildren().set(2, accountPane);
    }
    
    // Transaction history screen
    private void showTransactionHistory() {
        VBox transactionPane = new VBox(10);
        transactionPane.setPadding(new Insets(20));
        
        Label title = new Label("Transaction History");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        transactionPane.getChildren().addAll(title, new Label("Transaction history coming soon..."));
        
        ((VBox) rootLayout.getCenter()).getChildren().set(2, transactionPane);
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}