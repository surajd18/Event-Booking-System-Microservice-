package com.suraj.payment_service.service;

import com.suraj.payment_service.exception.PaymentFailedException;
import com.suraj.payment_service.exception.PaymentNotFoundException;
import com.suraj.payment_service.model.Payment;
import com.suraj.payment_service.model.PaymentRequestDTO;
import com.suraj.payment_service.model.PaymentResponseDTO;
import com.suraj.payment_service.model.PaymentStatus;
import com.suraj.payment_service.repository.PaymentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepo paymentRepo;

    public PaymentResponseDTO processPayment(PaymentRequestDTO paymentRequestDTO){
        Payment payment = Payment.builder()
                .userId(paymentRequestDTO.getUserId())
                .bookingId(paymentRequestDTO.getBookingId())
                .amount(paymentRequestDTO.getAmount())
                .status(PaymentStatus.PENDING)
                .transactionTime(LocalDateTime.now())
                .build();

        paymentRepo.save(payment);

        // Mock payment logic (for now, 80% success)
        boolean success = Math.random() > 0.2;

        if(success){
            payment.setStatus(PaymentStatus.SUCCESS);
            paymentRepo.save(payment);
        }else{
            payment.setStatus(PaymentStatus.FAILED);
            paymentRepo.save(payment);
            throw new PaymentFailedException("Payment Failed For Booking ID : "+payment.getBookingId());
        }

        return mapToResponse(payment);
    }

    public PaymentResponseDTO getPaymentById(String paymentId){
        return mapToResponse(paymentRepo.findById(paymentId).orElseThrow(
                ()->new PaymentNotFoundException("Payment with ID "+ paymentId + "Not Found")
        ));
    }

    public List<PaymentResponseDTO> getPaymentsByBookingId(String bookingId){
        List<Payment> payments = paymentRepo.findByBookingId(bookingId);

        List<PaymentResponseDTO> response = payments.stream()
                .map(this::mapToResponse)
                .toList();

        return response;
    }

    public List<PaymentResponseDTO> getPaymentsByUserId(String userId){
        List<Payment> payments = paymentRepo.findByUserId(userId);

        List<PaymentResponseDTO> response = payments.stream()
                .map(this::mapToResponse)
                .toList();

        return response;
    }

    private PaymentResponseDTO mapToResponse(Payment payment){
        PaymentResponseDTO paymentResponseDTO = PaymentResponseDTO.builder()
                .paymentId(payment.getId())
                .bookingId(payment.getBookingId())
                .userId(payment.getUserId())
                .status(payment.getStatus())
                .transactionTime(payment.getTransactionTime())
                .build();

        return paymentResponseDTO;
    }
}
