package com.suraj.booking_service.model;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class BookingResponseDTO {
    private String id;
    private String userId;
    private  String eventId;

    private BookingStatus status;
    private int seats;
    private BigDecimal amount;
}
