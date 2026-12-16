package com.banking.ai_banking_assistant.dto;
import com.banking.ai_banking_assistant.entity.Transaction;
import com.banking.ai_banking_assistant.entity.CurrencyCode;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class TransactionResponse {

    private String transactionReference;
    private String transactionType;
    private BigDecimal amount;
    private String status;
    private String description;
    private ZonedDateTime transactionDate;
    private String transactionTimeZone;
    private CurrencyCode currency;

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ZonedDateTime getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(ZonedDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getTransactionTimeZone() {
        return transactionTimeZone;
    }

    public void setTransactionTimeZone(String transactionTimeZone) {
        this.transactionTimeZone = transactionTimeZone;
    }

    public CurrencyCode getCurrency() {
        return currency;
    }

    public void setCurrency(CurrencyCode currency) {
        this.currency = currency;
    }

    public static TransactionResponse fromEntity(Transaction transaction) {

        TransactionResponse response = new TransactionResponse();

        response.setTransactionReference(
                transaction.getTransactionReference()
        );

        response.setTransactionType(
                transaction.getTransactionType().name()
        );

        response.setAmount(transaction.getAmount());

        response.setCurrency(
                transaction.getAccount().getCurrency()
        );

        response.setStatus(
                transaction.getStatus().name()
        );

        response.setDescription(
                transaction.getDescription()
        );

        ZoneId zoneId = ZoneId.of(
                transaction.getTransactionTimeZone()
        );

        response.setTransactionDate(
                transaction.getTransactionDate().atZone(zoneId)
        );

        response.setTransactionTimeZone(
                transaction.getTransactionTimeZone()
        );

        return response;
    }
}
