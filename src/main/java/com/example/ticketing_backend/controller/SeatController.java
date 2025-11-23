package com.example.ticketing_backend.controller;

import com.example.ticketing_backend.dto.SeatDto;
import com.example.ticketing_backend.services.SeatService;
import lombok.Getter;
import org.hibernate.internal.build.AllowSysOut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Getter
@RestController
@RequestMapping("/api/seats")
public class SeatController {
    private final SeatService seatService;

    @Autowired
    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }

    @PostMapping(path = "/save")
    public ResponseEntity<SeatDto> createSeat(@RequestBody SeatDto seatDto)
    {
        return new ResponseEntity<>(seatService.createSeat(seatDto), HttpStatus.CREATED);
    }

    @GetMapping(path = "/list")
    public ResponseEntity<List<SeatDto>> getAll()
    {
        return ResponseEntity.ok(seatService.getAll());
    }

    @GetMapping(path = "/{eventId}")
    public ResponseEntity<List<SeatDto>> getByEventId(Long eventId)
    {
        return ResponseEntity.ok(seatService.getByEventId(eventId));
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<SeatDto> getBySeatId(@PathVariable(name = "id") Long id)
    {
        return ResponseEntity.ok(seatService.getById(id));
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deleteSeat(@PathVariable(name = "id") Long id)
    {
        seatService.deleteSeat(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<SeatDto> updateSeat(@PathVariable(name = "id") Long id,@RequestBody SeatDto seatDto)
    {
        return ResponseEntity.ok(seatService.updateSeat(id, seatDto));
    }
}

