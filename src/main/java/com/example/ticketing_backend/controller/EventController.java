package com.example.ticketing_backend.controller;

import com.example.ticketing_backend.dto.EventDto;
import com.example.ticketing_backend.services.EventService;
import jakarta.validation.Valid;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Getter
@RestController
@RequestMapping("/api/events")
public class EventController {
    private final EventService eventService;

    @Autowired
    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping(path = "/add")
    public ResponseEntity<EventDto> addEvent(@Valid @RequestBody EventDto eventDto)
    {
        return new ResponseEntity<>(eventService.addEvent(eventDto), HttpStatus.CREATED);
    }

    @GetMapping(path = "/list")
    public ResponseEntity<List<EventDto>> eventList()
    {
        return ResponseEntity.ok(eventService.eventList());
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<EventDto> getById(@PathVariable(name = "id") Long id)
    {
        return ResponseEntity.ok(eventService.getById(id));
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable(name = "id") Long id)
    {
        eventService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<EventDto> updateEvent(@PathVariable(name = "id") Long id,@Valid @RequestBody EventDto eventDto)
    {
        return ResponseEntity.ok(eventService.updateEvent(id, eventDto));
    }
}

