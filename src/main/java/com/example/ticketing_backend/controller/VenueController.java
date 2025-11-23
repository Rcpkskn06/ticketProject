package com.example.ticketing_backend.controller;

import com.example.ticketing_backend.dto.VenueDto;
import com.example.ticketing_backend.services.VenueService;
import jakarta.validation.Valid;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Getter
@RestController
@RequestMapping("/api/venues")
public class VenueController {
    private final VenueService venueService;

    @Autowired
    public VenueController(VenueService venueService) {
        this.venueService = venueService;
    }

    @PostMapping(path = "/save")
    public ResponseEntity<VenueDto> createVenue(@Valid @RequestBody VenueDto venueDto)
    {
        return new ResponseEntity<>(venueService.createVenue(venueDto), HttpStatus.CREATED);
    }

    @GetMapping(path = "/list")
    public ResponseEntity<List<VenueDto>> getAll()
    {
        return ResponseEntity.ok(venueService.getAll());
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<VenueDto> getById(@PathVariable(name = "id") Long id)
    {
        return ResponseEntity.ok(venueService.getById(id));
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deleteVenue(@PathVariable(name = "id") Long id)
    {
        venueService.deleteVenue(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<VenueDto> updateVenue(@PathVariable(name = "id") Long id,@Valid @RequestBody VenueDto venueDto)
    {
        return ResponseEntity.ok(venueService.updateVenue(id, venueDto));
    }
}

