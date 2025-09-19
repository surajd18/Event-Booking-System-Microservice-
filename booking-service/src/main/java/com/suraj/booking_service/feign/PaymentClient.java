package com.suraj.booking_service.feign;

import com.suraj.booking_service.model.PaymentRequestDTO;
import com.suraj.booking_service.model.PaymentResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient("PAYMENT-SERVICE")
public interface PaymentClient {
    @PostMapping("/payments")
    public PaymentResponseDTO createPayment(@RequestBody PaymentRequestDTO paymentRequestDTO);
}
