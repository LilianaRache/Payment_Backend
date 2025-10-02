package com.proyect.payment_gateway.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Setter
@Getter
public class PaymentTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String currency;
    private Double amount;
    private String description;
    private String name;
    private String documentType;
    private String cardNumber;
    private String expiryDate;
    private String cvv;
    private LocalDateTime createdAt = LocalDateTime.now();
}