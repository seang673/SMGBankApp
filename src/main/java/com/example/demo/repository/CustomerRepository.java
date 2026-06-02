package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Customer;


import java.util.*;


public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Optional<Customer> findById(Long custId);
    Optional<Customer> findByFirstName(String firstName);
    Optional<Customer> findByLastName(String lastName);
    Optional<Customer> findByFirstNameAndLastName(String firstName, String lastName);
    List<Customer> findByIsPremium(boolean isPremium);

}



