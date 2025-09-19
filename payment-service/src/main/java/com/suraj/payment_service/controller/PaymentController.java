package com.suraj.payment_service.controller;

import com.suraj.payment_service.model.PaymentRequestDTO;
import com.suraj.payment_service.model.PaymentResponseDTO;
import com.suraj.payment_service.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public ResponseEntity<PaymentResponseDTO> createPayment(@RequestBody PaymentRequestDTO paymentRequestDTO){
        System.out.println("In Controller");
        return ResponseEntity.ok(paymentService.processPayment(paymentRequestDTO));
    }

    @GetMapping("/{paymentId}")
    public ResponseEntity<PaymentResponseDTO> getPaymentById(@PathVariable String paymentId){
        return ResponseEntity.ok(paymentService.getPaymentById(paymentId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<PaymentResponseDTO>> getPaymentsByUserId(@PathVariable String userId){
        return ResponseEntity.ok(paymentService.getPaymentsByUserId(userId));
    }

    @GetMapping("/booking/bookingId")
    public ResponseEntity<List<PaymentResponseDTO>> getPaymentsByBookingId(@PathVariable String bookingId){
        return ResponseEntity.ok(paymentService.getPaymentsByBookingId(bookingId));
    }
  }
