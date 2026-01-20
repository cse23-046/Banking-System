package com.bank.controller;

public class CustomerController {
    public CustomerController() {
        System.out.println("CustomerController created");
    }
    
    public void addCustomer(String name) {
        System.out.println("Controller: Adding customer " + name);
    }
}