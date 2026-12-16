package com.banking.ai_banking_assistant.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    @Column(unique = true, nullable = false)
    private String transactionReference ;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account ;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionType transactionType ;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount ;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionStatus status ;

    private String description ;

    @Column(nullable = false)
    private Instant transactionDate ;

    @Column(nullable = false, length = 50)
    private String transactionTimeZone ;

    public Transaction() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Instant getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(Instant transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getTransactionTimeZone() {
        return transactionTimeZone ;
    }

    public void setTransactionTimeZone(String transactionTimeZone) {
        this.transactionTimeZone = transactionTimeZone ;
    }
}
