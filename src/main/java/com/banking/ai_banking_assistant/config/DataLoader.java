package com.banking.ai_banking_assistant.config;

import com.banking.ai_banking_assistant.entity.*;
import com.banking.ai_banking_assistant.repository.AccountRepository;
import com.banking.ai_banking_assistant.repository.CustomerRepository;

import com.banking.ai_banking_assistant.repository.TransactionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.Instant;
import java.time.ZoneId;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(
            CustomerRepository customerRepository,
            AccountRepository accountRepository,
            TransactionRepository transactionRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            if (customerRepository.count() == 0) {

                // Create customers
                Customer customer1 = customerRepository.save(
                        new Customer("CUST001", "Allu Arjun", passwordEncoder.encode("password123"))
                );

                Customer customer2 = customerRepository.save(
                        new Customer("CUST002", "Priya Reddy", passwordEncoder.encode("password123"))
                );

                Customer customer3 = customerRepository.save(
                        new Customer("CUST003", "Arjun Kumar", passwordEncoder.encode("password123"))
                );

                // Create accounts and associate customers
                Account account1 = new Account(
                        "1001001001",
                        "Allu Arjun",
                        new BigDecimal("50000.00"),
                        "SAVINGS",
                        CurrencyCode.INR
                );
                account1.setCustomer(customer1);
                account1 = accountRepository.save(account1);

                Account account2 = new Account(
                        "1001001004",
                        "Allu Arjun",
                        new BigDecimal("90000"),
                        "CURRENT",
                        CurrencyCode.EUR
                );

                account2.setCustomer(customer1);
                account2 = accountRepository.save(account2);

                Account account3 = new Account(
                        "1001001002",
                        "Priya Reddy",
                        new BigDecimal("75000.00"),
                        "CURRENT",
                        CurrencyCode.INR
                );
                account3.setCustomer(customer2);
                account3 = accountRepository.save(account3);

                Account account4 = new Account(
                        "1001001003",
                        "Arjun Kumar",
                        new BigDecimal("25000.00"),
                        "SAVINGS",
                        CurrencyCode.USD
                );
                account4.setCustomer(customer3);
                account4 = accountRepository.save(account4);

                Instant now = Instant.now();

                String transactionTimeZone =
                        ZoneId.of("Asia/Kolkata").getId();

                transactionRepository.save(createTransaction("TXN10001", account1, TransactionType.DEBIT,
                        new BigDecimal("2500.00"),
                        TransactionStatus.SUCCESS,
                        "Elecrtricity Bill Payment",
                        now.minus(5, ChronoUnit.DAYS),
                        transactionTimeZone));

                transactionRepository.save(createTransaction(
                        "TXN10002", account1, TransactionType.CREDIT,
                        new BigDecimal("10000.00"), TransactionStatus.SUCCESS,
                        "Salary credited",
                        now.minus(4, ChronoUnit.DAYS), transactionTimeZone
                ));

                transactionRepository.save(createTransaction(
                        "TXN10003", account1, TransactionType.DEBIT,
                        new BigDecimal("1500.00"), TransactionStatus.FAILED,
                        "Online shopping payment",
                        now.minus(3, ChronoUnit.DAYS), transactionTimeZone
                ));

                transactionRepository.save(createTransaction(
                        "TXN10004", account1, TransactionType.DEBIT,
                        new BigDecimal("3000.00"), TransactionStatus.PENDING,
                        "Rent payment",
                        now.minus(2, ChronoUnit.DAYS), transactionTimeZone
                ));

                transactionRepository.save(createTransaction(
                        "TXN10005", account1, TransactionType.DEBIT,
                        new BigDecimal("500.00"), TransactionStatus.SUCCESS,
                        "Mobile recharge",
                        now.minus(1, ChronoUnit.DAYS), transactionTimeZone
                ));

                transactionRepository.save(createTransaction(
                        "TXN10006", account2, TransactionType.CREDIT,
                        new BigDecimal("20000.00"), TransactionStatus.SUCCESS,
                        "Business payment received",
                        now, transactionTimeZone
                ));

                transactionRepository.save(createTransaction(
                        "TXN10007", account2, TransactionType.DEBIT,
                        new BigDecimal("4500.00"), TransactionStatus.SUCCESS,
                        "Office supplies",
                        now.minus(2, ChronoUnit.DAYS), transactionTimeZone
                ));

                transactionRepository.save(createTransaction(
                        "TXN10008", account3, TransactionType.CREDIT,
                        new BigDecimal("15000.00"), TransactionStatus.SUCCESS,
                        "Salary credited",
                        now.minus(3, ChronoUnit.DAYS), transactionTimeZone
                ));

                transactionRepository.save(createTransaction(
                        "TXN10009", account3, TransactionType.DEBIT,
                        new BigDecimal("2000.00"), TransactionStatus.FAILED,
                        "ATM withdrawal",
                        now.minus(2, ChronoUnit.DAYS), transactionTimeZone
                ));

                transactionRepository.save(createTransaction(
                        "TXN10010", account4, TransactionType.DEBIT,
                        new BigDecimal("1000.00"), TransactionStatus.SUCCESS,
                        "Grocery payment",
                        now.minus(1, ChronoUnit.DAYS), transactionTimeZone
                ));

                transactionRepository.save(createTransaction(
                        "TXN10011", account4, TransactionType.CREDIT,
                        new BigDecimal("5000.00"), TransactionStatus.PENDING,
                        "Fund transfer received",
                        now, transactionTimeZone
                ));

                transactionRepository.save(createTransaction(
                        "TXN10012", account3, TransactionType.CREDIT,
                        new BigDecimal("3000.00"), TransactionStatus.SUCCESS,
                        "Refund received",
                        now.minus(5, ChronoUnit.HOURS), transactionTimeZone
                ));

                System.out.println("Sample customers and accounts loaded successfully!");
            }
        };
    }

    private Transaction createTransaction(
            String reference,
            Account account,
            TransactionType type,
            BigDecimal amount,
            TransactionStatus status,
            String description,
            Instant date,
            String timeZone) {

        Transaction transaction = new Transaction();
        transaction.setTransactionReference(reference);
        transaction.setAccount(account);
        transaction.setTransactionType(type);
        transaction.setAmount(amount);
        transaction.setStatus(status);
        transaction.setDescription(description);
        transaction.setTransactionDate(date);
        transaction.setTransactionTimeZone(timeZone);

        return transaction;
    }
}