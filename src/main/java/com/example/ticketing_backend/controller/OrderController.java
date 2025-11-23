package com.example.ticketing_backend.controller;

import com.example.ticketing_backend.dto.OrderDto;
import com.example.ticketing_backend.services.OrderService;
import jakarta.validation.Valid;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Getter
@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping(path = "/save")
    public ResponseEntity<OrderDto> createOrder(@Valid @RequestBody OrderDto orderDto)
    {
        return new ResponseEntity<>(orderService.createOrder(orderDto), HttpStatus.CREATED);
    }

    @GetMapping(path = "/list")
    public ResponseEntity<List<OrderDto>> getAll()
    {
        return ResponseEntity.ok(orderService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDto> getById(@PathVariable(name = "id") Long id)
    {
        return ResponseEntity.ok(orderService.getById(id));
    }

    @GetMapping(path = "/{eventId}")
    public ResponseEntity<List<OrderDto>> getByEventId(@PathVariable(name = "eventId") Long eventId)
    {
        return ResponseEntity.ok(orderService.getByEventId(eventId));
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable(name = "id") Long id)
    {
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<OrderDto> updateOrder(@PathVariable(name = "id") Long id,@Valid @RequestBody OrderDto orderDto)
    {
        return ResponseEntity.ok(orderService.updateOrder(id, orderDto));
    }
}

