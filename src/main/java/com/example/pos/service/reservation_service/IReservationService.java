package com.example.pos.service.reservation_service;

import com.example.pos.dto.ReservationResponse;
import com.example.pos.network.ResponseData;

public interface IReservationService {

    ResponseData<ReservationResponse> confirm(Long request);
}
