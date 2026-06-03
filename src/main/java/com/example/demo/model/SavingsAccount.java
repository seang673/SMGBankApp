package com.example.demo.model;

import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Entity;

@Document(collection = "savings_accounts")
public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String customerId, double balance) {
        super(customerId, balance);
        this.interestRate = 0.02;
    }

    public boolean withdraw(double amount) {
        if (getBalance() - amount < 100){
            return false;
        }
        setBalance(getBalance() - amount);
        return true;
    }

}
