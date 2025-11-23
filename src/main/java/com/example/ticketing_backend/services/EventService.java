package com.example.ticketing_backend.services;

import com.example.ticketing_backend.dto.EventDto;

import java.util.List;

public interface EventService {
    EventDto addEvent(EventDto eventDto);
    List<EventDto> eventList();
    EventDto getById(Long id);
    void deleteEvent(Long id);
    EventDto updateEvent(Long id,EventDto eventDto);
}
