package com.example.ticketing_backend.services;

import com.example.ticketing_backend.dto.OrderDto;

import java.util.List;

public interface OrderService {
    OrderDto createOrder(OrderDto orderDto);
    List<OrderDto> getAll();
    OrderDto getById(Long id);
    List<OrderDto> getByEventId(Long eventId);
    void deleteOrder(Long id);
    OrderDto updateOrder(Long id,OrderDto orderDto);
}
