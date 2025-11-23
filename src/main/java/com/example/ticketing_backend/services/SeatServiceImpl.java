package com.example.ticketing_backend.services;

import com.example.ticketing_backend.dto.SeatDto;
import com.example.ticketing_backend.entity.Seat;
import com.example.ticketing_backend.exception.NotFoundException;
import com.example.ticketing_backend.repository.SeatRepository;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Getter
@Service
public class SeatServiceImpl implements SeatService {
    private final SeatRepository seatRepository;

    @Autowired
    public SeatServiceImpl(SeatRepository seatRepository) {
        this.seatRepository = seatRepository;
    }

    private Seat mapToEntity(SeatDto seatDto)
    {
        return Seat.builder()
                .seatNumber(seatDto.getSeatNumber())
                .isReserved(seatDto.isReserved())
                .build();
    }

    private SeatDto mapToDto(Seat seat)
    {
        return SeatDto.builder()
                .id(seat.getId())
                .seatNumber(seat.getSeatNumber())
                .seatStatus(seat.getSeatStatus())
                .isReserved(seat.isReserved())
                .eventId(seat.getEventId())
                .orderId(seat.getOrderId())
                .build();
    }


    @Override
    public SeatDto createSeat(SeatDto seatDto) {
        Seat seat = mapToEntity(seatDto);
        seatRepository.save(seat);
        return mapToDto(seat);
    }

    @Override
    public List<SeatDto> getAll() {
        return seatRepository.findAll()
                .stream().map(this::mapToDto)
                .toList();
    }

    @Override
    public List<SeatDto> getByEventId(Long eventId) {
        return seatRepository.findByEventId(eventId)
                .stream().map(this::mapToDto)
                .toList();
    }

    @Override
    public SeatDto getById(Long id) {
        Seat seat = seatRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Event with id : " + id + "not found !"));
        return mapToDto(seat);
    }

    @Override
    public void deleteSeat(Long id) {
        if (!seatRepository.existsById(id))
        {
            throw new RuntimeException("Seat is not found !");
        }
        seatRepository.deleteById(id);
    }

    @Override
    public SeatDto updateSeat(Long id, SeatDto seatDto) {
        Seat seat = seatRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Event with id : " + id + "not found !"));
        seat.setSeatNumber(seatDto.getSeatNumber());
        seat.setSeatStatus(seatDto.getSeatStatus());

        Seat update = seatRepository.save(seat);
        return mapToDto(update);
    }
}

