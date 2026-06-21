package com.quickserve.payment.repository;

import com.quickserve.payment.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository
extends JpaRepository<Payment, Long> {
}