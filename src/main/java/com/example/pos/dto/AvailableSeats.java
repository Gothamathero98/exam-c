package com.example.pos.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public record AvailableSeats (Long busId,
                              String registrationNumber,
                              Long routeId,
                              LocalDate date,
                              LocalTime departureTime,
                              BigDecimal farePerSeat,
                              int availableSeatCount,
                              List<Integer> availableSeats) {
}
