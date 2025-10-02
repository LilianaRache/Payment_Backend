package com.proyect.payment_gateway.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.proyect.payment_gateway.model.PaymentTransaction;


public interface PaymentRepository extends JpaRepository<PaymentTransaction, Long> {
}
