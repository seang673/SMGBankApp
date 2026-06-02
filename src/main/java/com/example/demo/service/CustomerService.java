package com.example.demo.service;

import com.example.demo.model.Customer;
import com.example.demo.model.Account;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerService {

    @Autowired
    private final CustomerRepository customerRepository;

    @Autowired
    private final AccountRepository accountRepository;

    public CustomerService(CustomerRepository customerRepository, AccountRepository accountRepository) {
        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer getCustomer(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public Customer getCustomerByName(String name) {
        String[] nameParts = name.split(" ");
        return customerRepository.findByFirstName(nameParts[0])
                .or(() -> customerRepository.findByLastName(nameParts[1]))
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public List<Customer> getPremiumCustomers() {
        return customerRepository.findByIsPremium(true);
    }

    public Customer createCustomer(String firstName, String lastName) {
        Customer customer = new Customer(firstName, lastName);
        return customerRepository.save(customer);
    }

    public Customer updateCustomer(Long id, String firstName, String lastName) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        customer.setFirstName(firstName);
        customer.setLastName(lastName);
        return customerRepository.save(customer);
    }

    public void deleteCustomer(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        customerRepository.delete(customer);
    }

    public Account deposit(Long customerId, double amount) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        Account account = accountRepository.findByCustomer(customer)
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Account not found for customer"));
        account.deposit(amount);
        return accountRepository.save(account);
    }

    public boolean withdraw(Long customerId, double amount) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        Account account = accountRepository.findByCustomer(customer)
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Account not found for customer"));
        boolean ok = account.withdraw(amount);
        if (ok) accountRepository.save(account);
        return ok;
    }
}

