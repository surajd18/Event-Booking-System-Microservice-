package com.suraj.event_service.controller;

import com.suraj.event_service.model.Event;
import com.suraj.event_service.model.EventRequestDTO;
import com.suraj.event_service.model.EventResponseDTO;
import com.suraj.event_service.service.EventService;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {

    @Autowired
    private EventService eventService;

    @PostMapping
    public ResponseEntity<EventResponseDTO> createEvent(@Valid @RequestBody EventRequestDTO eventRequestDTO){
        return ResponseEntity.ok(eventService.createEvent(eventRequestDTO));
    }


    @GetMapping
    public ResponseEntity<List<EventResponseDTO>> getAllEvents(@RequestParam(required = false) String category,
                                                               @RequestParam(required = false) String location){
        System.out.println("In Event Controller");
        return ResponseEntity.ok(eventService.searchEvents(category,location));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventResponseDTO> getEvent(@PathVariable String id){
        return ResponseEntity.ok(eventService.getEvent(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventResponseDTO> updateEvent(@PathVariable String id,@RequestBody EventRequestDTO eventRequestDTO){
        return ResponseEntity.ok(eventService.updateEvent(id,eventRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable String id){
        eventService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/availability")
    public ResponseEntity<Boolean> checkAvailability(@PathVariable String id,@RequestParam int seats){
        System.out.println("In Event Controller");
        return ResponseEntity.ok(eventService.checkAvailabity(id,seats));
    }

    @PostMapping("/{id}/reserve")
    public ResponseEntity<Void> reserveSeats(@PathVariable String id,@RequestParam int seats){
        eventService.reserveSeats(id,seats);
        return  ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/release")
    public  ResponseEntity<Void> releaseSeats(@PathVariable String id,@RequestParam int seats){
        eventService.releaseSeats(id,seats);
        return ResponseEntity.ok().build();
    }
}
