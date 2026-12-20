package com.example.pos.service.reservation_service;

import com.example.pos.dto.ReservationResponse;
import com.example.pos.network.ResponseData;
import org.springframework.stereotype.Service;

@Service
public class reservationService implements IReservationService {


    @Override
    public ResponseData<ReservationResponse> confirm(Long request) {
        return null;
    }
}
