package com.example.pos.controller.available_seats_controller;

import com.example.pos.dto.AvailableSeats;
import com.example.pos.network.ApiResponseWrapper;
import com.example.pos.network.NetworkUtils;
import com.example.pos.service.seat_service.ISeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.List;

public class SeatController implements ISeatController{

    @Autowired
    private ISeatService seatService;

    @Override
    public ResponseEntity<ApiResponseWrapper<List<AvailableSeats>>> availableSeats(Long routeId, LocalDate date) {
        return NetworkUtils.wrap(seatService.availableSeats(routeId, date));
    }
}
