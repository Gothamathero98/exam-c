package com.example.pos.service.bus_service;


import com.example.pos.dto.BusRequest;
import com.example.pos.dto.BusResponse;
import com.example.pos.dto.RouteRequest;
import com.example.pos.dto.RouteResponse;
import com.example.pos.entity.bus_router.BusRoute;
import com.example.pos.mapper.BusMapper;
import com.example.pos.network.ResponseData;
import com.example.pos.repository.IBusRepository;
import com.example.pos.repository.IBusRouteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BusServiceImpl {


    @Autowired
    private IBusRepository busRepository;

    public ResponseData<BusResponse> createBus(BusRequest busRequest) {

        return busRepository.createBus(busRequest);


    }






}
