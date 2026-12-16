package com.banking.ai_banking_assistant.repository;

import com.banking.ai_banking_assistant.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByAccountNumber(String accountNumber) ;
    Optional<Account> findByCustomerNameIgnoreCase(String customerName);

    List<Account> findAllByCustomer_CustomerId(String customerId) ;
    Optional<Account> findByAccountNumberAndCustomer_CustomerId(String accountNumber, String customerId) ;
}
