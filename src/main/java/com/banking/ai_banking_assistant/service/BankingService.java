package com.banking.ai_banking_assistant.service;

import com.banking.ai_banking_assistant.dto.AccountBalanceResponse;
import com.banking.ai_banking_assistant.dto.TransactionSummaryResponse;
import com.banking.ai_banking_assistant.entity.Account;
import com.banking.ai_banking_assistant.entity.TransactionStatus;
import com.banking.ai_banking_assistant.entity.TransactionType;
import com.banking.ai_banking_assistant.exception.InvalidRequestException;
import com.banking.ai_banking_assistant.repository.AccountRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import com.banking.ai_banking_assistant.entity.Transaction;
import com.banking.ai_banking_assistant.repository.TransactionRepository;
import com.banking.ai_banking_assistant.dto.TransactionResponse;
import com.banking.ai_banking_assistant.entity.SummaryPeriod;
import com.banking.ai_banking_assistant.exception.AccountNotFoundException;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

@Service
public class BankingService {

    private final AccountRepository accountRepository ;
    private final TransactionRepository transactionRepository ;

    public BankingService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository ;
        this.transactionRepository = transactionRepository ;
    }

//    public BigDecimal getAccountBalance(String accountNumber) {
//
//        Account account = accountRepository.findByAccountNumber(accountNumber)
//                                        .orElseThrow(() ->
//                                                    new RuntimeException(
//                                                                        "Account not found : " + accountNumber
//                                                                        )
//                                                    ) ;
//        return account.getBalance() ;
//    }
//
//    public BigDecimal getAccountBalanceByCustomerName(String customerName) {
//
//        Account account = accountRepository
//                .findByCustomerNameIgnoreCase(customerName)
//                .orElseThrow(() ->
//                        new RuntimeException("Customer not found: " + customerName)
//                );
//
//        return account.getBalance();
//    }

    public List<String> getMyAccounts() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication() ;
        String customerId = authentication.getName() ;

        List<Account> accounts = accountRepository.findAllByCustomer_CustomerId(customerId) ;

        return accounts.stream()
                        .map(account -> account.getAccountNumber() +  " - " +
                                                account.getAccountType()
                        )
                        .collect(Collectors.toList()) ;
    }

    public AccountBalanceResponse getMyAccountBalance(String accountNumber) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String customerId = authentication.getName();

        Account account = accountRepository
                .findByAccountNumberAndCustomer_CustomerId(
                        accountNumber,
                        customerId
                )
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found or access denied")) ;

        return new AccountBalanceResponse(account.getAccountNumber(),
                account.getAccountType(),
                account.getBalance(),
                account.getCurrency());
    }

    public List<TransactionResponse> getMyTransactions(String accountNumber) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication() ;

        String customerId = authentication.getName();

        //First verify that the account belongs to the logged in customer
        Account account = accountRepository.findByAccountNumberAndCustomer_CustomerId(
                accountNumber, customerId
        ).orElseThrow(() ->
                new AccountNotFoundException("Account not found or access denied")) ;

        //Retrieve transactions for the verified account
        return transactionRepository.findTop5ByAccount_AccountNumberOrderByTransactionDateDesc(account.getAccountNumber())
                .stream()
                .map(TransactionResponse::fromEntity)
                .collect(Collectors.toList());
    }

    public List<TransactionResponse> getMyTransactionsByStatus(
            String accountNumber,
            TransactionStatus status) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String customerId = authentication.getName();

        // Verify account ownership
        Account account = accountRepository
                .findByAccountNumberAndCustomer_CustomerId(
                        accountNumber,
                        customerId
                )
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found or access denied")) ;

        // Retrieve transactions matching the requested status
        return transactionRepository
                .findAllByAccount_AccountNumberAndStatus(
                        account.getAccountNumber(),
                        status
                )
                .stream()
                .map(TransactionResponse::fromEntity)
                .collect(Collectors.toList());
    }

    public TransactionSummaryResponse getMyTransactionSummary(String accountNumber) {

        // Get the currently authenticated customer's ID
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication() ;

        String customerId = authentication.getName() ;

        //Validate that the selected account belongs to this customer
        Account account = accountRepository.findByAccountNumberAndCustomer_CustomerId(accountNumber, customerId)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found or access denied")) ;

        //Retrieve  all transactions for this account
        List<Transaction> transactions = transactionRepository.findAllByAccount_AccountNumber(account.getAccountNumber()) ;

//        //Initialize all amounts to Zero
//        BigDecimal successfulDebitAmount = BigDecimal.ZERO ;
//        BigDecimal successfulCreditAmount = BigDecimal.ZERO ;
//        BigDecimal failedAmount = BigDecimal.ZERO ;
//        BigDecimal pendingAmount = BigDecimal.ZERO ;
//
//        long successfulCount = 0 ;
//        long successfulDebitCount = 0;
//        long successfulCreditCount = 0;
//        long failedCount = 0 ;
//        long pendingCount = 0 ;
//
//        //Calculate amounts and counts
//        for(Transaction transaction : transactions) {
//            switch (transaction.getStatus()) {
//                case SUCCESS :
//                    successfulCount++ ;
//
//                    if(transaction.getTransactionType() == TransactionType.DEBIT) {
//                        successfulDebitAmount = successfulDebitAmount.add(transaction.getAmount()) ;
//                        successfulDebitCount++ ;
//                    }
//                    else if(transaction.getTransactionType() == TransactionType.CREDIT) {
//                        successfulCreditAmount = successfulCreditAmount.add(transaction.getAmount()) ;
//                        successfulCreditCount++ ;
//                    }
//                    break ;
//
//                case FAILED :
//                    failedCount++ ;
//                    failedAmount = failedAmount.add(transaction.getAmount()) ;
//                    break ;
//
//                case PENDING :
//                    pendingCount++ ;
//                    pendingAmount = pendingAmount.add(transaction.getAmount()) ;
//                    break ;
//            }
//        }

//        //Prepare the respone
//        TransactionSummaryResponse response = new TransactionSummaryResponse() ;
//
//        response.setAccountNumber(account.getAccountNumber());
//        response.setCurrency(account.getCurrency());
//
//        response.setSuccessfulDebitAmount(successfulDebitAmount);
//        response.setSuccessfulCreditAmount(successfulCreditAmount);
//        response.setFailedAmount(failedAmount);
//        response.setPendingAmount(pendingAmount);
//
//        response.setTotalTransactions(transactions.size());
//        response.setSuccessfulCount(successfulCount);
//        response.setSuccessfulDebitCount(successfulDebitCount);
//        response.setSuccessfulCreditCount(successfulCreditCount);
//        response.setFailedCount(failedCount);
//        response.setPendingCount(pendingCount);
//        return response ;

        return calculateTransactionSummary(account, transactions);
    }

    public TransactionSummaryResponse getMyTransactionSummary(
            String accountNumber,
            LocalDate startDate,
            LocalDate endDate) {

        if (startDate == null || endDate == null) {
            throw new InvalidRequestException("Start date and end date are required");
        }

        if (startDate.isAfter(endDate)) {
            throw new InvalidRequestException("Start date cannot be after end date");
        }

        // Get authenticated customer ID
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String customerId = authentication.getName();

        // Validate account ownership
        Account account = accountRepository
                .findByAccountNumberAndCustomer_CustomerId(
                        accountNumber, customerId)
                .orElseThrow(() ->
                        new AccountNotFoundException("Account not found or access denied")) ;

        // Reporting timezone for the Indian bank account
        ZoneId reportingZone = ZoneId.of("Asia/Kolkata");

        // Convert inclusive calendar dates into UTC boundaries
        Instant startInstant = startDate
                .atStartOfDay(reportingZone)
                .toInstant();

        Instant endInstant = endDate
                .plusDays(1)
                .atStartOfDay(reportingZone)
                .toInstant();

        // Retrieve transactions within the requested period
        List<Transaction> transactions =
                transactionRepository
                        .findAllByAccount_AccountNumberAndTransactionDateGreaterThanEqualAndTransactionDateLessThanOrderByTransactionDateDesc(
                                account.getAccountNumber(),
                                startInstant,
                                endInstant);

        // Reuse the existing summary calculation
        return calculateTransactionSummary(account, transactions);
    }

    private TransactionSummaryResponse calculateTransactionSummary(
            Account account,
            List<Transaction> transactions) {

        BigDecimal successfulDebitAmount = BigDecimal.ZERO;
        BigDecimal successfulCreditAmount = BigDecimal.ZERO;
        BigDecimal failedAmount = BigDecimal.ZERO;
        BigDecimal pendingAmount = BigDecimal.ZERO;

        long successfulCount = 0;
        long successfulDebitCount = 0;
        long successfulCreditCount = 0;
        long failedCount = 0;
        long pendingCount = 0;

        for (Transaction transaction : transactions) {

            switch (transaction.getStatus()) {

                case SUCCESS:
                    successfulCount++;

                    if (transaction.getTransactionType() == TransactionType.DEBIT) {
                        successfulDebitAmount =
                                successfulDebitAmount.add(transaction.getAmount());
                        successfulDebitCount++;

                    } else if (transaction.getTransactionType() == TransactionType.CREDIT) {
                        successfulCreditAmount =
                                successfulCreditAmount.add(transaction.getAmount());
                        successfulCreditCount++;
                    }
                    break;

                case FAILED:
                    failedCount++;
                    failedAmount = failedAmount.add(transaction.getAmount());
                    break;

                case PENDING:
                    pendingCount++;
                    pendingAmount = pendingAmount.add(transaction.getAmount());
                    break;
            }
        }

        TransactionSummaryResponse response = new TransactionSummaryResponse();

        response.setAccountNumber(account.getAccountNumber());
        response.setCurrency(account.getCurrency());

        response.setSuccessfulDebitAmount(successfulDebitAmount);
        response.setSuccessfulCreditAmount(successfulCreditAmount);
        response.setFailedAmount(failedAmount);
        response.setPendingAmount(pendingAmount);

        response.setSuccessfulDebitCount(successfulDebitCount);
        response.setSuccessfulCreditCount(successfulCreditCount);
        response.setSuccessfulCount(successfulCount);
        response.setFailedCount(failedCount);
        response.setPendingCount(pendingCount);
        response.setTotalTransactions(transactions.size());

        return response;
    }

    public TransactionSummaryResponse getMyTransactionSummaryByPeriod(
            String accountNumber,
            SummaryPeriod period) {

        if (period == null) {
            throw new InvalidRequestException("Summary period is required");
        }

        ZoneId reportingZone = ZoneId.of("Asia/Kolkata");

        LocalDate today = LocalDate.now(reportingZone);

        LocalDate startDate;
        LocalDate endDate;

        switch (period) {

            case CURRENT_MONTH:
                startDate = today.withDayOfMonth(1);
                endDate = today;
                break;

            case PREVIOUS_MONTH:
                startDate = today.minusMonths(1).withDayOfMonth(1);
                endDate = today.withDayOfMonth(1).minusDays(1);
                break;

            default:
                throw new InvalidRequestException("Unsupported summary period");
        }

        return getMyTransactionSummary(accountNumber, startDate, endDate);
    }
}
