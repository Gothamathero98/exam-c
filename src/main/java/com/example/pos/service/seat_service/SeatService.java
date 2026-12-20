package com.example.pos.service.seat_service;


import com.example.pos.dto.AvailableSeats;
import com.example.pos.network.ResponseDataPack;
import org.springframework.stereotype.Service;

import java.time.LocalDate;


@Service
public class SeatService implements ISeatService{


    @Override
    public ResponseDataPack<AvailableSeats> availableSeats(Long routeId, LocalDate date) {
        return null;
    }
}
