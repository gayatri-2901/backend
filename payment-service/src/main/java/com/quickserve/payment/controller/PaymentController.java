package com.quickserve.payment.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.quickserve.payment.entity.Payment;
import com.quickserve.payment.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(
            PaymentService service) {

        this.service = service;
    }

    @PostMapping
    public Payment pay(
            @RequestBody Payment payment) {

        return service.makePayment(
                payment);
    }

    @GetMapping
    public List<Payment> getAll() {

        return service.getAll();
    }
}