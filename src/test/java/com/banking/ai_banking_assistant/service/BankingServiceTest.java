package com.banking.ai_banking_assistant.service;

import com.banking.ai_banking_assistant.dto.TransactionSummaryResponse;
import com.banking.ai_banking_assistant.entity.Account;
import com.banking.ai_banking_assistant.exception.AccountNotFoundException;
import com.banking.ai_banking_assistant.exception.InvalidRequestException;
import com.banking.ai_banking_assistant.repository.AccountRepository;
import com.banking.ai_banking_assistant.repository.TransactionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.junit.jupiter.api.AfterEach;

import com.banking.ai_banking_assistant.entity.Transaction;
import com.banking.ai_banking_assistant.entity.TransactionType;
import com.banking.ai_banking_assistant.entity.TransactionStatus;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BankingServiceTest {

    @Mock
    private AccountRepository accountRepository ;

    @Mock
    private TransactionRepository transactionRepository ;

    @InjectMocks
    private BankingService bankingService ;

    @Test
    void shouldThrowExceptionWhenCustomerAccessAnotherCustomerAccount() {
        //Arrange
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                        "CUST001", null
                )
        );

        when(accountRepository.findByAccountNumberAndCustomer_CustomerId(
                "1001001002", "CUST001"
        )).thenReturn(Optional.empty()) ;

        //Act & Assert
        assertThrows(
                AccountNotFoundException.class,
                () -> bankingService.getMyAccountBalance("1001001002")
        ) ;

    }

    @Test
    void shouldThrowExceptionWhenStartDateIsAfterEndDate() {
        //Arrange
        LocalDate startDate = LocalDate.of(2026,12,10) ;
        LocalDate endDate = LocalDate.of(2026,12,1) ;

        //Act & Assert
        assertThrows(
                InvalidRequestException.class,
                () -> bankingService.getMyTransactionSummary(
                        "1001001001",
                        startDate,
                        endDate
                )
        ) ;
    }

    @Test
    void shouldThrowExceptionWhenStartDateIsNull() {
        //Arrange
        LocalDate startDate = null ;
        LocalDate endDate = LocalDate.of(2026, 12, 10) ;

        //Act & Assert
        assertThrows(
                InvalidRequestException.class,
                () -> bankingService.getMyTransactionSummary(
                        "1001001001",
                        startDate,
                        endDate
                )
        ) ;
    }

    @Test
    void shouldThrowExceptionWhenEndDateIsNull() {
        //Arrange
        LocalDate startDate = LocalDate.of(2026,12,1) ;
        LocalDate endDate = null ;

        //Act & Assert
        assertThrows(
                InvalidRequestException.class,
                () -> bankingService.getMyTransactionSummary(
                        "1001001001",
                        startDate,
                        endDate
                )
        ) ;
    }

    @Test
    void shouldValidateAccountOwnershipWhenDateRangeIsValid() {
        //Arrange
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("CUST001", null)
        );

        LocalDate startDate = LocalDate.of(2026,12,1) ;
        LocalDate endDate = LocalDate.of(2026, 12, 10) ;

        Account account = new Account() ;
        account.setAccountNumber("1001001001") ;

        when(accountRepository.findByAccountNumberAndCustomer_CustomerId(
                "1001001001", "CUST001"
        )).thenReturn(Optional.of(account)) ;

        when(transactionRepository.findAllByAccount_AccountNumberAndTransactionDateGreaterThanEqualAndTransactionDateLessThanOrderByTransactionDateDesc(
                any(String.class),
                any(Instant.class),
                any(Instant.class)
        )).thenReturn(List.of()) ;

        //Act
        bankingService.getMyTransactionSummary(
                "1001001001", startDate, endDate
        ) ;

        //Assert
        verify(accountRepository, times(1))
                .findByAccountNumberAndCustomer_CustomerId(
                        "1001001001","CUST001"
                ) ;

    }

    @Test
    void shouldCalculateTransactionSummaryCorrectly() {
        //Arrange
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("CUST001", null)
        );

        Account account = new Account() ;
        account.setAccountNumber("1001001001") ;

        List<Transaction> transactions = List.of(
                createTransaction(account, TransactionType.DEBIT,
                        new BigDecimal("2500.00"), TransactionStatus.SUCCESS),
                createTransaction(account, TransactionType.CREDIT,
                        new BigDecimal("10000.00"), TransactionStatus.SUCCESS),
                createTransaction(account, TransactionType.DEBIT,
                        new BigDecimal("1500.00"), TransactionStatus.FAILED),
                createTransaction(account, TransactionType.DEBIT,
                        new BigDecimal("3000.00"), TransactionStatus.PENDING)
        ) ;

        when(accountRepository.findByAccountNumberAndCustomer_CustomerId(
                "1001001001", "CUST001"
        )).thenReturn(Optional.of(account)) ;

        when(transactionRepository.findAllByAccount_AccountNumber(
                "1001001001"
        )).thenReturn(transactions) ;

        //Act
        TransactionSummaryResponse response = bankingService.getMyTransactionSummary("1001001001") ;

        //Assert
        assertEquals(new BigDecimal("2500.00"),
                response.getSuccessfulDebitAmount()) ;
        assertEquals(new BigDecimal("10000.00"),
                response.getSuccessfulCreditAmount());
        assertEquals(new BigDecimal("1500.00"),
                response.getFailedAmount());
        assertEquals(new BigDecimal("3000.00"),
                response.getPendingAmount());

        assertEquals(4, response.getTotalTransactions()) ;

        assertEquals(2, response.getSuccessfulCount());
        assertEquals(1, response.getSuccessfulDebitCount());
        assertEquals(1, response.getSuccessfulCreditCount());
        assertEquals(1, response.getFailedCount());
        assertEquals(1, response.getPendingCount());


    }

    @AfterEach
    void clearSecurityContext() {
        SecurityContextHolder.clearContext();
    }

    private Transaction createTransaction(
            Account account,
            TransactionType type,
            BigDecimal amount,
            TransactionStatus status) {

        Transaction transaction = new Transaction();

        transaction.setAccount(account);
        transaction.setTransactionType(type);
        transaction.setAmount(amount);
        transaction.setStatus(status);

        return transaction;
    }
}
