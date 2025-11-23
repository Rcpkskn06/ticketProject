package com.example.ticketing_backend.services;

import com.example.ticketing_backend.dto.*;
import com.example.ticketing_backend.entity.Order;
import com.example.ticketing_backend.entity.Seat;
import com.example.ticketing_backend.entity.Ticket;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Service
public class PurchaseService {
    private final OrderService orderService;
    private final SeatService seatService;
    private final TicketService ticketService;

    @Autowired
    public PurchaseService(OrderService orderService, SeatService seatService, TicketService ticketService) {
        this.orderService = orderService;
        this.seatService = seatService;
        this.ticketService = ticketService;
    }

    @Transactional
    public PurchaseResponse purchase(PurchaseRequest request)
    {
        OrderDto orderDto = new OrderDto();
        orderDto.setEventId(request.getEventId());
        orderDto.setCustomerName(request.getCustomerName());
        orderDto.setCustomerEmail(request.getCustomerEmail());
        orderDto.setTotalAmount(BigDecimal.valueOf(request.getSeatIds().size() * 100.0));
        orderDto = orderService.createOrder(orderDto);

        List<Ticket> tickets = new ArrayList<>();
        for (Long seatId : request.getSeatIds())
        {
            SeatDto seatDto = seatService.getById(seatId);
            if (seatDto == null || seatDto.isReserved())
            {
                throw new RuntimeException("Seçilen koltuk rezerve edilemez: seatId = " + seatId);
            }

            seatDto.setReserved(true);
            seatDto.setOrderId(orderDto.getId());
            seatService.updateSeat(seatId,seatDto);

            Ticket ticket = ticketService.createTicket(orderDto.getId(), seatId);
            tickets.add(ticket);

        }

        PurchaseResponse response = new PurchaseResponse();
        response.setOrderId(orderDto.getId());
        response.setTickets(tickets);
        return response;
    }
}
