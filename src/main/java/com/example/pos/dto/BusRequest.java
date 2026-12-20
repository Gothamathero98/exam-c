package com.example.pos.dto;

import com.example.pos.entity.Status;

import java.time.LocalTime;

public record BusRequest(String registrationNumber,
                         Long routeId,
                         Integer capacity,
                        LocalTime departureTime,
                         Status status) {
}
