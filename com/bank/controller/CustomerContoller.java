package com.bank.controller;

import com.bank.dao.CustomerDAO;
import com.bank.view.CustomerView;

public class CustomerController {
    private CustomerView view;
    private CustomerDAO customerDAO;
    
    public CustomerController(CustomerView view) {
        this.view = view;
        this.customerDAO = new CustomerDAO();
        setupEventHandlers();
    }
    
    private void setupEventHandlers() {
        view.getAddButton().setOnAction(event -> handleAddCustomer());
        view.getUpdateButton().setOnAction(event -> handleUpdateCustomer());
        view.getDeleteButton().setOnAction(event -> handleDeleteCustomer());
    }
    
    private void handleAddCustomer() {
        // Get data from VIEW
        String firstName = view.getFirstName();
        String lastName = view.getLastName();
        String email = view.getEmail();
        String phone = view.getPhone();
        
        // CONTROLLER: Input validation
        if (firstName == null || firstName.trim().isEmpty()) {
            System.out.println("Controller: First name required");
            return;
        }
        if (lastName == null || lastName.trim().isEmpty()) {
            System.out.println("Controller: Last name required");
            return;
        }
        if (email == null || !email.contains("@")) {
            System.out.println("Controller: Valid email required");
            return;
        }
        
        // CONTROLLER: Call BUSINESS LOGIC (DAO)
        System.out.println("Controller: Adding customer to database...");
        boolean success = customerDAO.addCustomer(firstName, lastName, email, phone);
        
        // CONTROLLER: Update VIEW based on result
        if (success) {
            System.out.println("Controller: Customer added successfully");
            view.clearForm();
            // Would refresh customer list in view
        } else {
            System.out.println("Controller: Failed to add customer");
        }
    }
    
    private void handleUpdateCustomer() {
        System.out.println("Controller: Update customer functionality");
        // Similar pattern: validate → call DAO → update view
    }
    
    private void handleDeleteCustomer() {
        System.out.println("Controller: Delete customer functionality");
        // Similar pattern
    }
    
    public void refreshCustomerList() {
        System.out.println("Controller: Refreshing customer list");
        // List<String> customers = customerDAO.getAllCustomers();
        // view.setCustomerList(customers);
    }
}