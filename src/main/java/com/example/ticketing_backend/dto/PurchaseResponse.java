package com.example.ticketing_backend.dto;

import com.example.ticketing_backend.entity.Ticket;
import lombok.Data;

import java.util.List;

@Data
public class PurchaseResponse {
    private Long orderId;
    private List<Ticket> tickets;
}

