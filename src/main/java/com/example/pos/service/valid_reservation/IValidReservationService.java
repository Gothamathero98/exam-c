package com.example.pos.service.valid_reservation;

import com.example.pos.dto.AvailableSeats;
import com.example.pos.network.ResponseDataPack;

import java.time.LocalDate;

public interface IValidReservationService {

    ResponseDataPack<AvailableSeats> availableSeats(Long routeId, LocalDate date);

}
