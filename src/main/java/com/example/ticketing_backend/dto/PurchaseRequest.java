package com.example.ticketing_backend.dto;

import lombok.Data;

import java.util.List;

@Data
public class PurchaseRequest {
    private Long eventId;
    private List<Long> seatIds;
    private String customerName;
    private String customerEmail;

}
