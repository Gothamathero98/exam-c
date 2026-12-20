package com.example.pos.controller.available_seats_controller;

import com.example.pos.constant.EndpointConstants;
import com.example.pos.dto.AvailableSeats;
import com.example.pos.network.ApiResponseWrapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(EndpointConstants.V1 + EndpointConstants.AVAILABLE_SEATS)
public interface ISeatController {

    @GetMapping()
    ResponseEntity<ApiResponseWrapper<List<AvailableSeats>>> availableSeats(
            @RequestParam Long routeId,
            @RequestParam LocalDate date);
}
