package com.proyect.payment_gateway.controller;


import com.proyect.payment_gateway.model.PaymentTransaction;
import com.proyect.payment_gateway.repository.PaymentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentRepository repository;

    public PaymentController(PaymentRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public PaymentTransaction createPayment(@RequestBody PaymentTransaction tx) {
        return repository.save(tx);
    }

    @GetMapping
    public List<PaymentTransaction> getPayments() {
        return repository.findAll();
    }

    @DeleteMapping
    public void deletePayment(@RequestBody PaymentTransaction tx) {
        repository.delete(tx);
    }
}
