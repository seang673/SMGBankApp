package com.example.demo.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.Account;
import com.example.demo.model.Customer;

public interface AccountRepository extends JpaRepository<Account, Long>{
    Optional<Account> findById(Long accNum);
    Optional<Account> findByCustomerCustId(Long customerId);
    List<Account> findByCustomer(Customer customer);
    List<Account> findAll();

}
