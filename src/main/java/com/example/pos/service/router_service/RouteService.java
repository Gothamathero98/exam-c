package com.example.pos.service.router_service;


import com.example.pos.dto.RouteRequest;
import com.example.pos.dto.RouteResponse;
import com.example.pos.entity.bus_router.BusRoute;
import com.example.pos.network.ResponseData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class RouteService implements IRouteService {

    @Autowired
    private RouteServiceImpl routeServiceImpl;

    @Override
    public ResponseData<RouteResponse> createRoute(RouteRequest routeRequest) {
        BusRoute busRoute = new BusRoute();

        return routeServiceImpl.createRoute(routeRequest);

    }



}
