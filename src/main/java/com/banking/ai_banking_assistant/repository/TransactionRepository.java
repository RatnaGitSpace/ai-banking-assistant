package com.banking.ai_banking_assistant.repository;

import com.banking.ai_banking_assistant.entity.Transaction;
import com.banking.ai_banking_assistant.entity.TransactionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findTop5ByAccount_AccountNumberOrderByTransactionDateDesc(String accountNumber) ;

    Optional<Transaction> findByTransactionReference(String transactionReference) ;

    List<Transaction> findAllByAccount_AccountNumberAndStatus(String accountNumber, TransactionStatus status) ;

    List<Transaction> findAllByAccount_AccountNumber(String accountNumber) ;

    List<Transaction> findAllByAccount_AccountNumberAndTransactionDateGreaterThanEqualAndTransactionDateLessThanOrderByTransactionDateDesc(
            String accountNumber,
            Instant startDate,
            Instant endDate
    ) ;
}
