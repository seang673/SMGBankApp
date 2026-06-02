package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.CustomerService;

import jakarta.annotation.Generated;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping("")
    public ResponseEntity<?> getAllCustomers() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getCustomer(@PathVariable Long id) {
        return ResponseEntity.ok(customerService.getCustomer(id));
    }
    @GetMapping("/{name}")
    public ResponseEntity<?> getCustomerByName(@PathVariable String name) {
        return ResponseEntity.ok(customerService.getCustomerByName(name));
    }
    @GetMapping("/premium")
    public ResponseEntity<?> getPremiumCustomers() {
        return ResponseEntity.ok(customerService.getPremiumCustomers());
    }
    @PostMapping("")
    public ResponseEntity<?> createCustomer(@RequestParam String firstName, @RequestParam String lastName) {
        return ResponseEntity.ok(customerService.createCustomer(firstName, lastName));
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCustomer(@PathVariable Long id, @RequestParam String firstName, @RequestParam String lastName) {
        return ResponseEntity.ok(customerService.updateCustomer(id, firstName, lastName));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.ok("Customer deleted");
    }

    @PostMapping("/{id}/deposit")
    public ResponseEntity<?> deposit(@PathVariable Long id, @RequestParam double amount) {
        return ResponseEntity.ok(customerService.deposit(id, amount));
    }

    @PostMapping("/{id}/withdraw")
    public ResponseEntity<?> withdraw(@PathVariable Long id, @RequestParam double amount) {
        boolean ok = customerService.withdraw(id, amount);
        if (ok) return ResponseEntity.ok("Withdrawal successful");
        else return ResponseEntity.badRequest().body("Withdrawal denied");
    }
}
