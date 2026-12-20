package com.example.pos.controller.summary_controller;

import com.example.pos.constant.EndpointConstants;
import com.example.pos.dto.BusSummary;
import com.example.pos.network.ApiResponseWrapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(EndpointConstants.V1 + EndpointConstants.BUS_SUMMARY)
public interface ISummaryController {

    @GetMapping()
    ResponseEntity<ApiResponseWrapper<List<BusSummary>>> summary(@RequestParam LocalDate date);
}
