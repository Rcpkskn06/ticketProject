package com.example.ticketing_backend.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDto {
    private Long id;
    private Long eventId;

    @NotNull(message = "Bu alan boş bırakılamaz")
    private String customerName;

    @NotNull(message = "Bu alan boş bırakılamaz")
    private String customerEmail;


    private BigDecimal totalAmount;
    private LocalDateTime createdAt;

}
