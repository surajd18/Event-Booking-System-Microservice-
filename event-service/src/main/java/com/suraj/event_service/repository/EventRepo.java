package com.suraj.event_service.repository;

import com.suraj.event_service.model.Event;
import com.suraj.event_service.model.EventResponseDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface EventRepo extends JpaRepository<Event,String> {

    public List<Event> findByCategory(String category);
    public List<Event> findByLocation(String location);
}
