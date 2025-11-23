package com.example.ticketing_backend.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VenueDto {
    private Long id;
    @NotNull(message = "Bu alan boş bırakılamaz")
    private String name;

    @NotNull(message = "Bu alan boş bırakılamaz")
    private String address;

}
