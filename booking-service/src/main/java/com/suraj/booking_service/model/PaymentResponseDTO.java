package com.suraj.booking_service.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentResponseDTO {
    private String paymentId;
    private String bookingId;
    private String userId;
    private PaymentStatus status;
    private LocalDateTime transactionTime;
}
