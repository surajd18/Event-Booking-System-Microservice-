package com.suraj.booking_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient("EVENT-SERVICE")
public interface EventClient {
    @GetMapping("/events/{id}/availability")
    public Boolean checkAvailability(@PathVariable String id, @RequestParam int seats);

    @PostMapping("/events/{id}/reserve")
    public void reserveSeats(@PathVariable String id,@RequestParam int seats);

    @PostMapping("/events/{id}/release")
    public void releaseSeats(@PathVariable String id,@RequestParam int seats);
}
