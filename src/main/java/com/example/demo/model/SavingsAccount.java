package com.example.demo.model;

import jakarta.persistence.Entity;

@Entity
public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount() {
        super();
        interestRate = 0.02;
    }

    public boolean withdraw(double amount) {
        if (getBalance() - amount < 100){
            return false;
        }
        setBalance(getBalance() - amount);
        return true;
    }

}
