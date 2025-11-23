package com.example.ticketing_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "seat")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "eventId")
    private Long eventId;

    @Column(name = "seatNumber")
    private String seatNumber;

    @Enumerated(EnumType.STRING)
    private SeatStatus seatStatus = SeatStatus.AVAILABLE;

    @Column(name = "orderId")
    private Long orderId;

    @Column(name = "isReserved")
    private boolean isReserved;

    public enum SeatStatus
    {
        AVAILABLE,
        BOOKED
    }
}

