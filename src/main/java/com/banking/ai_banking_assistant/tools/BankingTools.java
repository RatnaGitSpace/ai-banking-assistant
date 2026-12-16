package com.banking.ai_banking_assistant.tools;

import com.banking.ai_banking_assistant.dto.AccountBalanceResponse;
import com.banking.ai_banking_assistant.dto.TransactionResponse;
import com.banking.ai_banking_assistant.dto.TransactionSummaryResponse;
import com.banking.ai_banking_assistant.entity.Account;
import com.banking.ai_banking_assistant.entity.Transaction;
import com.banking.ai_banking_assistant.entity.TransactionStatus;
import com.banking.ai_banking_assistant.service.BankingService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import com.banking.ai_banking_assistant.entity.SummaryPeriod;

import java.math.BigDecimal;
import java.util.List;

@Component
public class BankingTools {

    private BankingService bankingService ;

    public BankingTools (BankingService bankingService) {
        this.bankingService = bankingService ;
    }

    @Tool(description = "Get the list of bank accounts belonging to the currently authenticated customer. Use this when the customer asks what accounts they have.")
    public List<String> getMyAccounts() {
        return bankingService.getMyAccounts() ;
    }

    @Tool(description = "Get the balance, account type, and currency of a selected account belonging to the currently authenticated customer. Use this only after the customer has selected an account number.")
    public AccountBalanceResponse getMyAccountBalance(String accountNumber) {
        return bankingService.getMyAccountBalance(accountNumber);
    }

    @Tool(description = "Get the transaction history for a selected bank account belonging to the currently authenticated customer. Use this when the customer asks for recent transactions or transaction history.")
    public List<TransactionResponse> getMyTransactions(String accountNumber) {
        return bankingService.getMyTransactions(accountNumber) ;
    }

    @Tool(description = "Get all transactions with a specific status for a selected account belonging to the currently authenticated customer. Use SUCCESS for successful transactions, FAILED for failed transactions, and PENDING for pending transactions.")
    public List<TransactionResponse> getMyTransactionsByStatus(String accountNumber, TransactionStatus status) {
        return bankingService.getMyTransactionsByStatus(accountNumber, status) ;
    }

    @Tool(description = "Get the overall transaction summary for a selected bank account belonging to the currently authenticated customer. Returns successful debit and credit amounts, failed and pending amounts, transaction counts and currency. Use this when the customer asks for a transaction summary.")
    public TransactionSummaryResponse getMyTransactionSummary(String accountNumber) {
        return bankingService.getMyTransactionSummary(accountNumber) ;
    }

    @Tool(description = "Get a transaction summary for a selected account belonging to the currently authenticated customer, between a start date and end date. Both dates are inclusive. Dates must be provided in yyyy-MM-dd format. Use this when the customer asks for a summary for a specific date range.")
    public TransactionSummaryResponse getMyTransactionSummaryByDateRange(
            String accountNumber,
            LocalDate startDate,
            LocalDate endDate) {

        return bankingService.getMyTransactionSummary(
                accountNumber,
                startDate,
                endDate);
    }

    @Tool(description = "Get the transaction summary for the current or previous calendar month for a selected account belonging to the currently authenticated customer. Use CURRENT_MONTH for this month and PREVIOUS_MONTH for last month.")
    public TransactionSummaryResponse getMyTransactionSummaryByPeriod(
            String accountNumber,
            SummaryPeriod period) {

        return bankingService.getMyTransactionSummaryByPeriod(
                accountNumber,
                period);
    }
}
