package com.example.pos.controller.bus_controller;

import com.example.pos.constant.EndpointConstants;
import com.example.pos.dto.BusRequest;
import com.example.pos.dto.BusResponse;
import com.example.pos.network.ApiResponseWrapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(EndpointConstants.V1 + EndpointConstants.BUS)
public interface IBusController {


    @PostMapping()
    ResponseEntity<ApiResponseWrapper<BusResponse>> createBus(@RequestBody BusRequest busRequest);



}
