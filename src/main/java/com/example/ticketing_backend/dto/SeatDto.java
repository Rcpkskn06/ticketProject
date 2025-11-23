package com.example.ticketing_backend.dto;

import com.example.ticketing_backend.entity.Seat;
import com.example.ticketing_backend.entity.Venue;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SeatDto {
    private Long id;
    private Long eventId;
    private String seatNumber;
    private Seat.SeatStatus seatStatus;
    private Long orderId;
    private boolean isReserved;
}

