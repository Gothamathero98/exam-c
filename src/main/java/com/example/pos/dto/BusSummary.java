package com.example.pos.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record BusSummary(Long busId,
                         String registrationNumber,
                         Long routeId,
                         LocalDate date,
                         int totalSeats,
                         int heldSeats,
                         int confirmedSeats,
                         int availableSeats,
                         BigDecimal totalRevenue) {
}
