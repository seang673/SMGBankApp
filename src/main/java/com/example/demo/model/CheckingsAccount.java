package com.example.demo.model;

public class CheckingsAccount extends Account {
    private double overdraftLimit;

    public CheckingsAccount(Customer customer, double balance) {
        super(customer, balance);
        this.overdraftLimit = 500;
    }


    @Override
    public boolean withdraw(double amount) {
        if (getBalance() - amount < -overdraftLimit) return false;
        setBalance(getBalance() - amount);
        return true;
    }

}
