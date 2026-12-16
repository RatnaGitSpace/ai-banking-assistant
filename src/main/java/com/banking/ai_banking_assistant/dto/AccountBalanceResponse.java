package com.banking.ai_banking_assistant.dto;

import com.banking.ai_banking_assistant.entity.CurrencyCode;

import java.math.BigDecimal;

public class AccountBalanceResponse {

    private String accountNumber;
    private String accountType;
    private BigDecimal balance;
    private CurrencyCode currency;

    public AccountBalanceResponse() {
    }

    public AccountBalanceResponse(
            String accountNumber,
            String accountType,
            BigDecimal balance,
            CurrencyCode currency) {

        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
        this.currency = currency;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public CurrencyCode getCurrency() {
        return currency;
    }

    public void setCurrency(CurrencyCode currency) {
        this.currency = currency;
    }
}