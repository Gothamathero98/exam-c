package com.example.pos.controller.reservation_controller;

import com.example.pos.constant.EndpointConstants;
import com.example.pos.dto.ReservationResponse;
import com.example.pos.network.ApiResponseWrapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(EndpointConstants.V1 + EndpointConstants.RESERVATIONS)
public interface IReservationController {

    @PostMapping()
    ResponseEntity<ApiResponseWrapper<ReservationResponse>> confirm(
            @PathVariable Long reservationId);
}
