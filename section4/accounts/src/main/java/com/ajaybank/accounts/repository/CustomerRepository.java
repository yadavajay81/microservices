package com.ajaybank.accounts.repository;

import com.ajaybank.accounts.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    // find customer by mobile number
    Optional<Customer> findByMobileNumber(String mobileNumber);

    // find customer by mobile number and email
    Optional<Customer> findByMobileNumberAndEmail(String mobileNumber, String email);
}
