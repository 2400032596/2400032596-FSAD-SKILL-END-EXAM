package com.klef.fsad.exam.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.klef.fsad.exam.model.Payment;
import com.klef.fsad.exam.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService service;

    @PostMapping
    public Payment addPayment(@RequestBody Payment p) {
        return service.addPayment(p);
    }

    @GetMapping
    public List<Payment> getPayments() {
        return service.getAllPayments();
    }
}