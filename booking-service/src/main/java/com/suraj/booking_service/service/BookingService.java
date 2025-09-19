package com.suraj.booking_service.service;

import com.suraj.booking_service.exception.BookingNotFoundException;
import com.suraj.booking_service.exception.PaymentFailedException;
import com.suraj.booking_service.exception.SeatNotAvailableException;
import com.suraj.booking_service.feign.EventClient;
import com.suraj.booking_service.feign.PaymentClient;
import com.suraj.booking_service.model.*;
import com.suraj.booking_service.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class BookingService {
    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private EventClient eventClient;

    @Autowired
    private PaymentClient paymentClient;
    public BookingResponseDTO createBooking(BookingRequestDTO bookingRequestDTO) {

        // 1. Check seat availability
        Boolean available = eventClient.checkAvailability(bookingRequestDTO.getEventId(),bookingRequestDTO.getSeats());

        if(!available){
            throw new SeatNotAvailableException("Seats Are FUll");
        }

        // 2. Create booking with PENDING
        Booking booking = Booking.builder()
                .eventId(bookingRequestDTO.getEventId())
                .userId(bookingRequestDTO.getUserId())
                .status(BookingStatus.PENDING)
                .seats(bookingRequestDTO.getSeats())
                .amount(bookingRequestDTO.getAmount())
                .createdAt(LocalDateTime.now()).build();

        bookingRepository.save(booking);

        // 3. Reserve seats in Event Service

        try{
            eventClient.reserveSeats(bookingRequestDTO.getEventId(), bookingRequestDTO.getSeats());

            // 4. Call Payment Service
            PaymentRequestDTO paymentRequestDTO = PaymentRequestDTO.builder()
                    .bookingId(booking.getId())
                    .userId(booking.getUserId())
                    .amount(booking.getAmount()).build();

            PaymentResponseDTO paymentResponseDTO= paymentClient.createPayment(paymentRequestDTO);

            if(paymentResponseDTO.getStatus() == PaymentStatus.SUCCESS){
                booking.setStatus(BookingStatus.CONFIRMED);
            }else{
                booking.setStatus(BookingStatus.CANCELLED);
                eventClient.releaseSeats(booking.getEventId(), booking.getSeats());

                throw new PaymentFailedException("Payment failed for booking: " + booking.getId());
            }
        } catch (Exception e) {
            booking.setStatus(BookingStatus.CANCELLED);
            eventClient.releaseSeats(booking.getEventId(), booking.getSeats());
            throw e;
        }

        bookingRepository.save(booking);

        return mapTOResponse(booking);
    }

    private BookingResponseDTO mapTOResponse(Booking booking){
        BookingResponseDTO bookingResponseDTO = BookingResponseDTO.builder()
                .id(booking.getId())
                .eventId(booking.getEventId())
                .userId(booking.getUserId())
                .amount(booking.getAmount())
                .seats(booking.getSeats())
                .build();

        return bookingResponseDTO;
    }

    public BookingResponseDTO getBookingById(String id) {
        Booking booking = bookingRepository.findById(id).orElseThrow(()->new BookingNotFoundException("Booking Not Found with ID : "+id));
        return mapTOResponse(booking);
    }

    public void cancelBooking(String id) {

        Booking booking = bookingRepository.findById(id).orElseThrow(()->new BookingNotFoundException("Booking Not Found with ID : "+id));

        booking.setStatus(BookingStatus.CANCELLED);

        eventClient.releaseSeats(booking.getId(), booking.getSeats());

        bookingRepository.deleteById(id);
    }
}
