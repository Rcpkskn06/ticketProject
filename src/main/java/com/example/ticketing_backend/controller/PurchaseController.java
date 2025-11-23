package com.example.ticketing_backend.controller;

import com.example.ticketing_backend.dto.PurchaseRequest;
import com.example.ticketing_backend.dto.PurchaseResponse;
import com.example.ticketing_backend.services.PurchaseService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Getter
@RestController
@RequestMapping("/api/purchases")
public class PurchaseController {
    private final PurchaseService purchaseService;

    @Autowired
    public PurchaseController(PurchaseService purchaseService) {
        this.purchaseService = purchaseService;
    }

    @PostMapping
    public PurchaseResponse purchase(@RequestBody PurchaseRequest request)
    {
        return purchaseService.purchase(request);
    }
}

