package com.example.pos.service.bus_service;

import com.example.pos.dto.BusRequest;
import com.example.pos.dto.BusResponse;
import com.example.pos.dto.RouteRequest;
import com.example.pos.dto.RouteResponse;
import com.example.pos.network.ResponseData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class BusService implements IBusService{

    @Autowired
    private BusServiceImpl busServiceImpl;


    @Override
    public ResponseData<BusResponse> createBus(BusRequest busRequest) {
        try {
            return busServiceImpl.createBus(busRequest);
        } catch (Exception e) {
            return ResponseData.error(HttpStatus.CONFLICT, "Registration number already exists");
        }
    }


}
