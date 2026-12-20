package com.example.pos.controller.route_controller;

import com.example.pos.constant.EndpointConstants;
import com.example.pos.dto.RouteRequest;
import com.example.pos.dto.RouteResponse;
import com.example.pos.network.ApiResponseWrapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(EndpointConstants.V1 + EndpointConstants.ROUTES)
public interface IRouteController {


    @PostMapping()
    ResponseEntity<ApiResponseWrapper<RouteResponse>> createRoute(@RequestBody RouteRequest routeRequest);

}
