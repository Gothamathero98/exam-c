package com.example.pos.controller.valid_Reservation_controller;

import com.example.pos.dto.AvailableSeats;
import com.example.pos.network.ApiResponseWrapper;
import com.example.pos.network.NetworkUtils;
import com.example.pos.service.valid_reservation.IValidReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.List;

public class ValidReservationController implements IValidReservationController {

    @Autowired
    private IValidReservationService validReservationService;

    @Override
    public ResponseEntity<ApiResponseWrapper<List<AvailableSeats>>> reservation(Long routeId, LocalDate date) {
        return NetworkUtils.wrap(validReservationService.availableSeats(routeId, date));
    }
}
