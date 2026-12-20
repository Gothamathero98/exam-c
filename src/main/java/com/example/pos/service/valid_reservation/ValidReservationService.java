package com.example.pos.service.valid_reservation;

import com.example.pos.dto.AvailableSeats;
import com.example.pos.network.ResponseDataPack;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ValidReservationService implements IValidReservationService{
    @Override
    public ResponseDataPack<AvailableSeats> availableSeats(Long routeId, LocalDate date) {
        return null;
    }
}
