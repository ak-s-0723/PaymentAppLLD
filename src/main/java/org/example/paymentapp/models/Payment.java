package org.example.paymentapp.models;

public class Payment {
    private Long id;
    private Double amount;
    private Transaction transaction;
    private String paymentGatewayReferenceId;
    private PaymentGateway paymentGateway;
}
