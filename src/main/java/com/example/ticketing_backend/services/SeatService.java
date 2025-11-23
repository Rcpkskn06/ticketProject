package com.example.ticketing_backend.services;

import com.example.ticketing_backend.dto.SeatDto;

import java.util.List;

public interface SeatService {
    SeatDto createSeat(SeatDto seatDto);
    List<SeatDto> getAll();
    List<SeatDto> getByEventId(Long eventId);
    SeatDto getById(Long id);
    void deleteSeat(Long id);
    SeatDto updateSeat(Long id,SeatDto seatDto);
}
