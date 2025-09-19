package com.suraj.event_service.service;

import com.suraj.event_service.exception.EventNotFoundException;
import com.suraj.event_service.exception.SeatNotAvailableException;
import com.suraj.event_service.model.Event;
import com.suraj.event_service.model.EventRequestDTO;
import com.suraj.event_service.model.EventResponseDTO;
import com.suraj.event_service.repository.EventRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    @Autowired
    private EventRepo eventRepo;

    public EventResponseDTO createEvent(@Valid EventRequestDTO eventRequestDTO) {
        Event event = Event.builder()
                .title(eventRequestDTO.getTitle())
                .description(eventRequestDTO.getDescription())
                .category(eventRequestDTO.getCategory())
                .location(eventRequestDTO.getLocation())
                .eventDateTime(eventRequestDTO.getEventDateTime())
                .totalSeats(eventRequestDTO.getTotalSeats())
                .availableSeats(eventRequestDTO.getTotalSeats())
                .price(eventRequestDTO.getPrice())
                .build();

        return mapToResponse(eventRepo.save(event));
    }

    public List<EventResponseDTO> getAllEvents(){
        return eventRepo.findAll().stream().map(this::mapToResponse).toList();
    }

    public List<EventResponseDTO> searchEvents(String category, String location) {
        if(category != null){
            return eventRepo.findByCategory(category).stream().map(this::mapToResponse).toList();
        }
        if(location!=null){
            return eventRepo.findByLocation(location).stream().map(this::mapToResponse).toList();
        }

        return getAllEvents();
    }

    public void deleteEvent(String id) {
        eventRepo.deleteById(id);
    }

    private EventResponseDTO mapToResponse(Event event){
        return EventResponseDTO.builder()
                .id(event.getId())
                .title(event.getTitle())
                .description(event.getDescription())
                .category(event.getCategory())
                .location(event.getLocation())
                .eventDateTime(event.getEventDateTime())
                .totalSeats(event.getTotalSeats())
                .availableSeats(event.getAvailableSeats())
                .price(event.getPrice())
                .createdAt(event.getCreatedAt())
                .build();
    }

    public EventResponseDTO getEvent(String id) {

        Event event = eventRepo.findById(id).orElseThrow(()->new EventNotFoundException(id));
        return mapToResponse(event);
    }

    public EventResponseDTO updateEvent(String id, EventRequestDTO newEvent) {
        Event event = eventRepo.findById(id).orElseThrow(()->new EventNotFoundException(id));

        event.setTitle(newEvent.getTitle());
        event.setCategory(newEvent.getCategory());
        event.setDescription(newEvent.getDescription());
        event.setLocation(newEvent.getLocation());
        event.setEventDateTime(newEvent.getEventDateTime());
        event.setTotalSeats(newEvent.getTotalSeats());
        event.setAvailableSeats(newEvent.getTotalSeats());
        event.setPrice(newEvent.getPrice());

        return mapToResponse(eventRepo.save(event));
    }

    public Boolean checkAvailabity(String id, int seats) {

        Event event = eventRepo.findById(id).orElseThrow(
                ()-> new EventNotFoundException(id)
        );
        if(event.getAvailableSeats()>seats){
            return true;
        }
        return false;
    }

    public void  reserveSeats(String id, int seats) {
        Event event = eventRepo.findById(id).orElseThrow(()->new EventNotFoundException(id));

        if(event.getAvailableSeats()<seats){
            throw new SeatNotAvailableException("No Seats Available");
        }

        event.setAvailableSeats(event.getAvailableSeats()-seats);
        eventRepo.save(event);
    }

    public void releaseSeats(String id, int seats) {

        Event event = eventRepo.findById(id).orElseThrow(()->new EventNotFoundException(id));

        event.setAvailableSeats(event.getAvailableSeats()+seats);
    }
}
