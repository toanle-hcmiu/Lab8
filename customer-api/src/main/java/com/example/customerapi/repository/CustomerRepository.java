package com.example.customerapi.repository;

import com.example.customerapi.entity.Customer;
import com.example.customerapi.entity.CustomerStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    
    // Find customer by customer code
    Optional<Customer> findByCustomerCode(String customerCode);
    
    // Find customer by email
    Optional<Customer> findByEmail(String email);
    
    // Check if customer code exists
    boolean existsByCustomerCode(String customerCode);
    
    // Check if email exists
    boolean existsByEmail(String email);
    
    // Find customers by status
    List<Customer> findByStatus(CustomerStatus status);
}

