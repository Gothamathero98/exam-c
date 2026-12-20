package com.example.pos.service.seat_service;

import com.example.pos.dto.AvailableSeats;
import com.example.pos.network.ResponseDataPack;

import java.time.LocalDate;

public interface ISeatService {

    ResponseDataPack<AvailableSeats> availableSeats(Long routeId, LocalDate date);
}
