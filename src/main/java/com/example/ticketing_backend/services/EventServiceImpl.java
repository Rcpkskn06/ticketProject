package com.example.ticketing_backend.services;

import com.example.ticketing_backend.dto.EventDto;
import com.example.ticketing_backend.entity.Event;
import com.example.ticketing_backend.exception.NotFoundException;
import com.example.ticketing_backend.repository.EventRepository;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Getter
@Service
public class EventServiceImpl implements EventService {
    private final EventRepository eventRepository;

    @Autowired
    public EventServiceImpl(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    private Event mapToEntity(EventDto eventDto)
    {
        return Event.builder()
                .title(eventDto.getTitle())
                .venue(eventDto.getVenue())
                .description(eventDto.getDescription())
                .eventDate(eventDto.getEventDate())
                .build();
    }

    private EventDto mapToDto(Event event)
    {
        return EventDto.builder()
                .id(event.getId())
                .description(event.getDescription())
                .title(event.getTitle())
                .venue(event.getVenue())
                .eventDate(event.getEventDate())
                .build();
    }


    @Override
    public EventDto addEvent(EventDto eventDto) {
        Event event = mapToEntity(eventDto);
        eventRepository.save(event);
        return mapToDto(event);
    }

    @Override
    public List<EventDto> eventList() {
        return eventRepository
                .findAll().
                stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public EventDto getById(Long id) {
        Event event = eventRepository
                .findById(id).orElseThrow(() -> new NotFoundException("Event with id : " + id + "not found !"));
        return mapToDto(event);
    }

    @Override
    public void deleteEvent(Long id) {
        if (!eventRepository.existsById(id))
        {
            throw new RuntimeException("Event is not found !");
        }
        eventRepository.deleteById(id);
    }

    @Override
    public EventDto updateEvent(Long id, EventDto eventDto) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Event with id : " + id + "not found !"));
        event.setTitle(eventDto.getTitle());
        event.setDescription(eventDto.getDescription());
        event.setEventDate(eventDto.getEventDate());

        Event update = eventRepository.save(event);
        return mapToDto(update);
    }
}

