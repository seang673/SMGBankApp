package com.example.demo.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Account;
import com.example.demo.model.Customer;

@Repository
public interface AccountRepository extends MongoRepository<Account, Long>{
    Optional<Account> findById(String id);
    Optional<Account> findByCustomerCustId(Long customerId);
    List<Account> findByCustomer(Customer customer);
    List<Account> findAll();

}
