package com.example.pos.controller.summary_controller;

import com.example.pos.dto.BusSummary;
import com.example.pos.network.ApiResponseWrapper;
import com.example.pos.network.NetworkUtils;
import com.example.pos.service.summary_service.ISummaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.List;

public class SummaryController implements ISummaryController{

    @Autowired
    private ISummaryService summaryService;

    @Override
    public ResponseEntity<ApiResponseWrapper<List<BusSummary>>> summary(LocalDate date) {
        return NetworkUtils.wrap(summaryService.summary(date));
    }
}
