package com.example.ticketing_backend.services;

import com.example.ticketing_backend.dto.TicketDto;
import com.example.ticketing_backend.entity.Ticket;
import com.example.ticketing_backend.repository.TicketRepository;
import com.example.ticketing_backend.util.PdfGenerator;
import com.example.ticketing_backend.util.QRGenerator;
import com.google.zxing.WriterException;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

import static com.example.ticketing_backend.util.QRGenerator.generateBase64QRCode;

@Getter
@Service
public class TicketServiceImpl implements TicketService {
    private final TicketRepository ticketRepository;

    @Autowired
    public TicketServiceImpl(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    private TicketDto mapToDto(Ticket ticket)
    {
        return TicketDto.builder()
                .id(ticket.getId())
                .seatId(ticket.getSeatId())
                .orderId(ticket.getOrderId())
                .build();
    }

    @Override
    public Ticket createTicket(Long orderId, Long seatId) {
        Ticket ticket = new Ticket();
        ticket.setOrderId(orderId);
        ticket.setSeatId(seatId);
        ticket.setCode(UUID.randomUUID().toString());
        ticket = ticketRepository.save(ticket);

        try {
            String qr = generateBase64QRCode(ticket.getCode(),300,300);
            ticket.setQrImageBase64(qr);

        } catch (Exception e)
        {
            throw new RuntimeException("QR oluşturulamadı", e);
        }

        return ticketRepository.save(ticket);
    }

    @Override
    public List<TicketDto> getByOrderId(Long orderId) {
        return ticketRepository.findByOrderId(orderId)
                .stream().map(this::mapToDto)
                .toList();
    }

    @Override
    public List<TicketDto> getAll() {
        return ticketRepository.findAll()
                .stream().map(this::mapToDto)
                .toList();
    }

    public String generatePdf(Long ticketId)
    {
        Ticket ticket = ticketRepository.findById(ticketId).orElse(null);
        if (ticket == null)
        {
            throw new RuntimeException("Bilet bulunamadı");
        }
        try {
            return PdfGenerator.generateTicketPdfBase64(ticket);
        }catch (Exception e)
        {
            throw new RuntimeException("PDF oluşturulamadı");
        }
    }
}

