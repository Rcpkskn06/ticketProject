package com.example.ticketing_backend.services;

import com.example.ticketing_backend.dto.VenueDto;

import java.util.List;

public interface VenueService {
    VenueDto createVenue(VenueDto venueDto);
    List<VenueDto> getAll();
    VenueDto getById(Long id);
    void deleteVenue(Long id);
    VenueDto updateVenue(Long id,VenueDto venueDto);
}
