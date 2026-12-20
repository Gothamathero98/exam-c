package com.example.pos.dto;

import com.example.pos.entity.Status;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record RouteRequest(String routeCode,
                           String origin,
                           String destination,
                           BigDecimal farePerSeat,
                           Status status) {
}
