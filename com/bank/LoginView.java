package com.bank.view;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;

public class LoginView {
    private VBox view;
    private TextField usernameField;
    private PasswordField passwordField;
    private Button loginButton;
    private Label titleLabel;
    
    public LoginView() {
        createView();
    }
    
    private void createView() {
        view = new VBox(15);
        view.setPadding(new Insets(30));
        
        titleLabel = new Label("Banking System Login");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        
        usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setMaxWidth(250);
        
        passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(250);
        
        loginButton = new Button("Login");
        loginButton.setStyle("-fx-font-size: 14px; -fx-padding: 8 20;");
        
        view.getChildren().addAll(titleLabel, usernameField, passwordField, loginButton);
    }
    
    public VBox getView() { return view; }
    public String getUsername() { return usernameField.getText(); }
    public String getPassword() { return passwordField.getText(); }
    public Button getLoginButton() { return loginButton; }
    
    public void clear() {
        usernameField.clear();
        passwordField.clear();
    }
}