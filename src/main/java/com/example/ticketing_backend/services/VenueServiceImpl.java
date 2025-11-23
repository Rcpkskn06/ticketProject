package com.example.ticketing_backend.services;

import com.example.ticketing_backend.dto.VenueDto;
import com.example.ticketing_backend.entity.Venue;
import com.example.ticketing_backend.exception.NotFoundException;
import com.example.ticketing_backend.repository.VenueRepository;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Getter
@Service
public class VenueServiceImpl implements VenueService {
    private final VenueRepository venueRepository;

    @Autowired
    public VenueServiceImpl(VenueRepository venueRepository) {
        this.venueRepository = venueRepository;
    }

    private Venue mapToEntity(VenueDto venueDto)
    {
        return Venue.builder()
                .name(venueDto.getName())
                .address(venueDto.getAddress())
                .build();
    }

    private VenueDto mapToDto(Venue venue)
    {
        return VenueDto.builder()
                .id(venue.getId())
                .name(venue.getName())
                .address(venue.getAddress())
                .build();
    }


    @Override
    public VenueDto createVenue(VenueDto venueDto) {
        Venue venue = mapToEntity(venueDto);
        venueRepository.save(venue);
        return mapToDto(venue);
    }

    @Override
    public List<VenueDto> getAll() {
        return venueRepository.findAll()
                .stream().map(this::mapToDto)
                .toList();
    }

    @Override
    public VenueDto getById(Long id) {
        Venue venue = venueRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Event with id : " + id + "not found !"));
        return mapToDto(venue);
    }

    @Override
    public void deleteVenue(Long id) {
        if (!venueRepository.existsById(id))
        {
            throw new RuntimeException("Venue is not found !");
        }
        venueRepository.deleteById(id);
    }

    @Override
    public VenueDto updateVenue(Long id, VenueDto venueDto) {
        Venue venue = venueRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Event with id : " + id + "not found !"));
        venue.setName(venueDto.getName());
        venue.setAddress(venueDto.getAddress());

        Venue update = venueRepository.save(venue);
        return mapToDto(update);
    }
}

