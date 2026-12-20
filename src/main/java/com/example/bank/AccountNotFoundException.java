package com.example.bank;

public class AccountNotFoundException extends Exception {
	private static final long serialVersionUID = 1L;
    public AccountNotFoundException(String accountNumber) {
        super("Account not found: " + accountNumber);
    }
}