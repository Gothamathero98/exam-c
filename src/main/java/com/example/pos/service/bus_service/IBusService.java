package com.example.pos.service.bus_service;

import com.example.pos.dto.BusRequest;
import com.example.pos.dto.BusResponse;
import com.example.pos.dto.RouteRequest;
import com.example.pos.dto.RouteResponse;
import com.example.pos.network.ResponseData;

public interface IBusService {

    ResponseData<BusResponse> createBus(BusRequest busRequest);

}
