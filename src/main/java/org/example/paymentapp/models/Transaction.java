package org.example.paymentapp.models;

public class Transaction {
    private Long id;
    private Double amount;
    private User fromUser;
    private User toUser;
    private String accountNumber;
    private String ifscCode;
    private TransactionType transactionType;


}
