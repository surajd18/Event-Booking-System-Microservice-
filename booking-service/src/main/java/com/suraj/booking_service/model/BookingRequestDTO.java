package com.suraj.booking_service.model;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class BookingRequestDTO {
    private String userId;
    private  String eventId;
    private int seats;
    private BigDecimal amount;
}
