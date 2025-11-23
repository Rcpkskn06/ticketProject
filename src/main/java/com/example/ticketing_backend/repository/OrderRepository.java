package com.example.ticketing_backend.repository;

import com.example.ticketing_backend.dto.OrderDto;
import com.example.ticketing_backend.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long> {
    List<Order> findByEventId(Long eventId);
}
