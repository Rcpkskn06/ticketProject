package com.example.ticketing_backend.services;

import com.example.ticketing_backend.dto.OrderDto;
import com.example.ticketing_backend.entity.Order;
import com.example.ticketing_backend.exception.NotFoundException;
import com.example.ticketing_backend.repository.OrderRepository;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Getter
@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;

    @Autowired
    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    private Order mapToEntity(OrderDto orderDto)
    {
        return Order.builder()
                .customerName(orderDto.getCustomerName())
                .customerEmail(orderDto.getCustomerEmail())
                .totalAmount(orderDto.getTotalAmount())
                .createdAt(orderDto.getCreatedAt())
                .build();
    }

    private OrderDto mapToDto(Order order)
    {
        return OrderDto.builder()
                .id(order.getId())
                .eventId(order.getEventId())
                .customerName(order.getCustomerName())
                .customerEmail(order.getCustomerEmail())
                .totalAmount(order.getTotalAmount())
                .createdAt(order.getCreatedAt())
                .build();
    }

    @Override
    public OrderDto createOrder(OrderDto orderDto) {
        Order order = mapToEntity(orderDto);
        orderRepository.save(order);
        return mapToDto(order);
    }

    @Override
    public List<OrderDto> getAll() {
        return orderRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public OrderDto getById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Event with id : " + id + "not found !"));
        return mapToDto(order);
    }

    @Override
    public List<OrderDto> getByEventId(Long eventId) {
        return orderRepository.findByEventId(eventId)
                .stream().map(this::mapToDto)
                .toList();
    }

    @Override
    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id))
        {
            throw new RuntimeException("Order is not found !");
        }
        orderRepository.deleteById(id);
    }

    @Override
    public OrderDto updateOrder(Long id, OrderDto orderDto) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Event with id : " + id + "not found !"));
        order.setCustomerName(orderDto.getCustomerName());
        order.setCustomerEmail(orderDto.getCustomerEmail());
        order.setTotalAmount(orderDto.getTotalAmount());
        order.setCreatedAt(orderDto.getCreatedAt());

        Order update = orderRepository.save(order);
        return mapToDto(update);
    }
}
