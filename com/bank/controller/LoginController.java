package com.bank.controller;

import com.bank.view.LoginView;

public class LoginController {
    private LoginView view;
    
    public LoginController(LoginView view) {
        this.view = view;
        setupEventHandlers();
    }
    
    private void setupEventHandlers() {
        // Connects UI event to controller logic
        view.getLoginButton().setOnAction(event -> handleLogin());
    }
    
    private void handleLogin() {
        // 1. Get input from VIEW (UI layer)
        String username = view.getUsername();
        String password = view.getPassword();
        
        // 2. CONTROLLER: Validate input
        if (username == null || username.trim().isEmpty()) {
            System.out.println("Controller: Username cannot be empty");
            return;
        }
        if (password == null || password.trim().isEmpty()) {
            System.out.println("Controller: Password cannot be empty");
            return;
        }
        
        // 3. CONTROLLER: Would call BUSINESS LOGIC (DAO/Service)
        System.out.println("Controller: Validating credentials...");
        System.out.println("Controller: Would call UserDAO.validateLogin()");
        
        // 4. CONTROLLER: Process result and update VIEW
        // boolean isValid = userService.validateLogin(username, password);
        // if (isValid) { navigateToDashboard(); } else { showError(); }
        
        System.out.println("Controller: Login attempt for user: " + username);
    }
    
    // Additional controller methods
    public void clearLoginForm() {
        view.clear();
    }
}