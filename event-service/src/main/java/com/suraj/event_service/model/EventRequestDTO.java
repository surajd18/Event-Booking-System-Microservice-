package com.suraj.event_service.model;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventRequestDTO {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Description is required")
    private String description;

    @NotBlank(message = "Category is required")
    private String category;

    @NotBlank(message = "Location is required")
    private String location;

    @Future(message = "Event date must be in the future")
    private LocalDateTime eventDateTime;

    @Min(value = 1,message = "Total seats must be at least 1")
    private Integer totalSeats;

    @DecimalMin(value = "0.0", message = "Price must be positive")
    private Double price;
}
