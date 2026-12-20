package com.example.pos.controller.route_controller;

import com.example.pos.dto.RouteRequest;
import com.example.pos.dto.RouteResponse;
import com.example.pos.network.ApiResponseWrapper;
import com.example.pos.network.NetworkUtils;
import com.example.pos.service.router_service.IRouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

public class RouteController implements IRouteController {

    @Autowired
    private IRouteService routeService;

    @Override
    public ResponseEntity<ApiResponseWrapper<RouteResponse>> createRoute(RouteRequest routeRequest) {
        return NetworkUtils.wrap(routeService.createRoute(routeRequest));
    }

}
