package com.example.ticketing_backend.controller;

import com.example.ticketing_backend.dto.TicketDto;
import com.example.ticketing_backend.entity.Ticket;
import com.example.ticketing_backend.services.TicketService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Getter
@RestController
@RequestMapping("/api/tickets")
public class TicketController {
    private final TicketService ticketService;

    @Autowired
    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping(path = "/add/{orderId}/{seatId}")
    public ResponseEntity<Ticket> createTicket(@RequestParam Long orderId,
                                               @RequestParam Long seatId)
    {
        return new ResponseEntity<>(ticketService.createTicket(orderId, seatId), HttpStatus.CREATED);
    }

    @GetMapping(path = "/{orderId}")
    public ResponseEntity<List<TicketDto>> getByOrderId(@PathVariable(name = "orderId") Long orderId)
    {
        return ResponseEntity.ok(ticketService.getByOrderId(orderId));
    }

    @GetMapping(path = "/list")
    public ResponseEntity<List<TicketDto>> getAll()
    {
        return ResponseEntity.ok(ticketService.getAll());
    }

    @GetMapping(path = "/{ticketId}")
    public ResponseEntity<String> generatePdf(@PathVariable(name = "ticketId") Long ticketId)
    {
        return ResponseEntity.ok(ticketService.generatePdf(ticketId));
    }


}

