package com.example.pos.service.router_service;

import com.example.pos.dto.RouteRequest;
import com.example.pos.dto.RouteResponse;
import com.example.pos.network.ResponseData;


public interface IRouteService {

    ResponseData<RouteResponse> createRoute(RouteRequest routeRequest);
}
