package com.example.demo.service;
import com.example.demo.model.Account;
import com.example.demo.model.CheckingsAccount;
import com.example.demo.model.Customer;
import com.example.demo.repository.AccountRepository;
import com.example.demo.repository.CustomerRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private CustomerRepository customerRepo;

    public Account getAccount(Long id) {
        return accountRepo.findById(id).orElseThrow(() -> new RuntimeException("Account not found"));
    }
    public Iterable<Account> getAllAccounts() {
        return accountRepo.findAll();
    }

    public Account getAccountByName(String name) {
        Customer customer = customerRepo.findByFirstName(name)
            .or(() -> customerRepo.findByLastName(name))
            .orElseThrow(() -> new RuntimeException("Customer not found"));
        return accountRepo.findByCustomer(customer)
            .stream()
            .findFirst()
            .orElseThrow(() -> new RuntimeException("Account not found for customer"));
    }

    public Account createAccount(String name, double balance) {
        String[] nameParts = name.split(" ");
        Customer customer = customerRepo.findByFirstName(nameParts[0])
            .or(() -> customerRepo.findByLastName(nameParts[1]))
            .orElseGet(() -> {
                Customer newCustomer = new Customer();
                newCustomer.setFirstName(nameParts[0]);
                newCustomer.setLastName(nameParts.length > 1 ? nameParts[1] : "");
                return customerRepo.save(newCustomer);
            });

        Account account = new CheckingsAccount(customer, balance);
        return accountRepo.save(account);
    }

    public Account updateAccount(Long id, String name, double balance) {
        Account account = accountRepo.findById(id).orElseThrow(() -> new RuntimeException("Account not found"));
        account.setBalance(balance);

        Customer customer = customerRepo.findByFirstName(name)
            .or(() -> customerRepo.findByLastName(name))
            .orElseGet(() -> {
                Customer newCustomer = new Customer();
                newCustomer.setFirstName(name);
                newCustomer.setLastName("");
                return customerRepo.save(newCustomer);
            });

        account.setCustomer(customer);
        return accountRepo.save(account);
    }

    public void deleteAccount(Long id) {
        Account account = accountRepo.findById(id).orElseThrow(() -> new RuntimeException("Account not found"));
        accountRepo.delete(account);
    }

    public Account deposit(Long accNum, double amount) {
        Account acc = accountRepo.findById(accNum).orElseThrow();
        acc.deposit(amount);
        return accountRepo.save(acc);
    }

    public Account withdraw(Long accNum, double amount) {
        Account acc = accountRepo.findById(accNum).orElseThrow();
        boolean ok = acc.withdraw(amount);
        if (ok){
            return accountRepo.save(acc);
        }
        throw new RuntimeException("Insufficient funds");
    }
}

