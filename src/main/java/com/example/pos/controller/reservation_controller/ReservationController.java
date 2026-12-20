package com.example.pos.controller.reservation_controller;

import com.example.pos.dto.ReservationResponse;
import com.example.pos.network.ApiResponseWrapper;
import com.example.pos.network.NetworkUtils;
import com.example.pos.service.reservation_service.IReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

public class ReservationController implements IReservationController{

    @Autowired
    private IReservationService reservationService;


    @Override
    public ResponseEntity<ApiResponseWrapper<ReservationResponse>> confirm(Long reservationId) {

        return NetworkUtils.wrap(reservationService.confirm(reservationId));
    }
}
