package com.quickserve.payment.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.quickserve.payment.entity.Payment;
import com.quickserve.payment.repository.PaymentRepository;

@Service
public class PaymentService {

    private final PaymentRepository repository;

    public PaymentService(
            PaymentRepository repository) {

        this.repository = repository;
    }

    public Payment makePayment(
            Payment payment) {

        payment.setPaymentStatus(
                "SUCCESS");

        return repository.save(
                payment);
    }

    public List<Payment> getAll() {

        return repository.findAll();
    }
}