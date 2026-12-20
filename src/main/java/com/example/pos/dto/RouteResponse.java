package com.example.pos.dto;

import com.example.pos.entity.Status;

import java.math.BigDecimal;

public record RouteResponse(Long id,
                            String routeCode,
                            String origin,
                            String destination,
                            BigDecimal farePerSeat,
                            Status status) {
}
