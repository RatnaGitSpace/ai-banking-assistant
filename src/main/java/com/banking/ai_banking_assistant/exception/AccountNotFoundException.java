package com.banking.ai_banking_assistant.exception;

public class AccountNotFoundException extends RuntimeException{
    public AccountNotFoundException(String message) {
        super(message) ;
    }
}
