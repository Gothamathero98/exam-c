package com.example.pos.service.router_service;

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
public class RouteServiceImpl {

    @Autowired
    private BusMapper busMapper;

    @Autowired
    private IBusRouteRepository busRouteRepository;


    public ResponseData<RouteResponse> createRoute(RouteRequest routeRequest) {
        BusRoute busRoute = busMapper.toDto(routeRequest);
        return ResponseData.created(busMapper.toDto(busRouteRepository.save(busRoute)), "Route created");
    }


}
