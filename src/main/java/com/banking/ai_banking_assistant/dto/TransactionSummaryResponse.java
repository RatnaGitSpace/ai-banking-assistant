package com.banking.ai_banking_assistant.dto;

import com.banking.ai_banking_assistant.entity.CurrencyCode;

import java.math.BigDecimal;

public class TransactionSummaryResponse {

    private String accountNumber;
    private CurrencyCode currency;

    private BigDecimal successfulDebitAmount = BigDecimal.ZERO;
    private BigDecimal successfulCreditAmount = BigDecimal.ZERO;
    private BigDecimal failedAmount = BigDecimal.ZERO;
    private BigDecimal pendingAmount = BigDecimal.ZERO;

    private long totalTransactions;
    private long successfulCount;
    private long successfulDebitCount;
    private long successfulCreditCount;
    private long failedCount;
    private long pendingCount;

    public TransactionSummaryResponse() {
    }

    // Getters and Setters

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public CurrencyCode getCurrency() {
        return currency;
    }

    public void setCurrency(CurrencyCode currency) {
        this.currency = currency;
    }

    public BigDecimal getSuccessfulDebitAmount() {
        return successfulDebitAmount;
    }

    public void setSuccessfulDebitAmount(BigDecimal successfulDebitAmount) {
        this.successfulDebitAmount = successfulDebitAmount;
    }

    public BigDecimal getSuccessfulCreditAmount() {
        return successfulCreditAmount;
    }

    public void setSuccessfulCreditAmount(BigDecimal successfulCreditAmount) {
        this.successfulCreditAmount = successfulCreditAmount;
    }

    public BigDecimal getFailedAmount() {
        return failedAmount;
    }

    public void setFailedAmount(BigDecimal failedAmount) {
        this.failedAmount = failedAmount;
    }

    public BigDecimal getPendingAmount() {
        return pendingAmount;
    }

    public void setPendingAmount(BigDecimal pendingAmount) {
        this.pendingAmount = pendingAmount;
    }

    public long getTotalTransactions() {
        return totalTransactions;
    }

    public void setTotalTransactions(long totalTransactions) {
        this.totalTransactions = totalTransactions;
    }

    public long getSuccessfulCount() {
        return successfulCount;
    }

    public void setSuccessfulCount(long successfulCount) {
        this.successfulCount = successfulCount;
    }

    public long getSuccessfulDebitCount() {
        return successfulDebitCount;
    }

    public void setSuccessfulDebitCount(long successfulDebitCount) {
        this.successfulDebitCount = successfulDebitCount;
    }

    public long getSuccessfulCreditCount() {
        return successfulCreditCount;
    }

    public void setSuccessfulCreditCount(long successfulCreditCount) {
        this.successfulCreditCount = successfulCreditCount;
    }

    public long getFailedCount() {
        return failedCount;
    }

    public void setFailedCount(long failedCount) {
        this.failedCount = failedCount;
    }

    public long getPendingCount() {
        return pendingCount;
    }

    public void setPendingCount(long pendingCount) {
        this.pendingCount = pendingCount;
    }
}