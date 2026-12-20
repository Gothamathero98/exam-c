package com.example.pos.dto;

import com.example.pos.entity.Status;

import java.time.LocalTime;

public record BusResponse(Long id, String registrationNumber, Long routeId, Integer capacity, LocalTime departureTime, Status status) {
}
