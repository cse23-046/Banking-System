package com.bank.view;

import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;

public class CustomerView {
    private VBox view;
    private TextField firstNameField;
    private TextField lastNameField;
    private TextField emailField;
    private TextField phoneField;
    private Button addButton;
    private Button updateButton;
    private Button deleteButton;
    private TextArea customerListArea;
    
    public CustomerView() {
        createView();
    }
    
    private void createView() {
        view = new VBox(15);
        view.setPadding(new Insets(20));
        
        Label title = new Label("Customer Management");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        // Form
        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(10));
        
        form.add(new Label("First Name:"), 0, 0);
        firstNameField = new TextField();
        firstNameField.setPromptText("Enter first name");
        form.add(firstNameField, 1, 0);
        
        form.add(new Label("Last Name:"), 0, 1);
        lastNameField = new TextField();
        lastNameField.setPromptText("Enter last name");
        form.add(lastNameField, 1, 1);
        
        form.add(new Label("Email:"), 0, 2);
        emailField = new TextField();
        emailField.setPromptText("Enter email");
        form.add(emailField, 1, 2);
        
        form.add(new Label("Phone:"), 0, 3);
        phoneField = new TextField();
        phoneField.setPromptText("Enter phone");
        form.add(phoneField, 1, 3);
        
        // Buttons
        HBox buttonBox = new HBox(10);
        addButton = new Button("Add Customer");
        updateButton = new Button("Update");
        deleteButton = new Button("Delete");
        buttonBox.getChildren().addAll(addButton, updateButton, deleteButton);
        
        // Customer list
        customerListArea = new TextArea();
        customerListArea.setPromptText("Customer list will appear here");
        customerListArea.setPrefHeight(200);
        
        view.getChildren().addAll(title, form, buttonBox, new Separator(), customerListArea);
    }
    
    public VBox getView() { return view; }
    public String getFirstName() { return firstNameField.getText(); }
    public String getLastName() { return lastNameField.getText(); }
    public String getEmail() { return emailField.getText(); }
    public String getPhone() { return phoneField.getText(); }
    public Button getAddButton() { return addButton; }
    public Button getUpdateButton() { return updateButton; }
    public Button getDeleteButton() { return deleteButton; }
    public TextArea getCustomerListArea() { return customerListArea; }
    
    public void clearForm() {
        firstNameField.clear();
        lastNameField.clear();
        emailField.clear();
        phoneField.clear();
    }
    
    public void setCustomerList(String text) {
        customerListArea.setText(text);
    }
}