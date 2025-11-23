package com.example.ticketing_backend.services;

import com.example.ticketing_backend.dto.TicketDto;
import com.example.ticketing_backend.entity.Ticket;

import java.util.List;

public interface TicketService {
    Ticket createTicket(Long orderId, Long seatId);
    List<TicketDto> getByOrderId(Long orderId);
    List<TicketDto> getAll();
    String generatePdf(Long ticketId);
}
