package com.bank.model;

public class Customer {
    private String customerId;
    private String firstName;
    private String lastName;
    private String address;
    private String phone;
    private String email;
    
    // Constructor with 6 parameters
    public Customer(String customerId, String firstName, String lastName, 
                    String address, String phone, String email) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.phone = phone;
        this.email = email;
    }
    
    public String getFullName() { 
        return firstName + " " + lastName; 
    }
    public String getCustomerId() { return customerId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
}