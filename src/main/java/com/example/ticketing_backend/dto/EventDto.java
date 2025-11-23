package com.example.ticketing_backend.dto;

import com.example.ticketing_backend.entity.Venue;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventDto {
    private Long id;

    @NotNull(message = "Bu alan boş bırakılamaz")
    private String title;

    @NotNull(message = "Bu alan boş bırakılamaz")
    private String description;

    @NotNull(message = "Bu alan boş bırakılamaz")
    private LocalDateTime eventDate;


    private Venue venue;
}
