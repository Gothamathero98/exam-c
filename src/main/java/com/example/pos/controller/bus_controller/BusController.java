package com.example.pos.controller.bus_controller;

import com.example.pos.dto.BusRequest;
import com.example.pos.dto.BusResponse;
import com.example.pos.network.ApiResponseWrapper;
import com.example.pos.network.NetworkUtils;
import com.example.pos.service.bus_service.IBusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

public class BusController implements IBusController{

    @Autowired
    private IBusService busService;


    @Override
    public ResponseEntity<ApiResponseWrapper<BusResponse>> createBus(BusRequest busRequest) {
        return NetworkUtils.wrap(busService.createBus(busRequest));
    }
}
