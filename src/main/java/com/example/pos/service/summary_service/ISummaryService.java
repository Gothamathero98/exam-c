package com.example.pos.service.summary_service;

import com.example.pos.dto.BusSummary;
import com.example.pos.network.ResponseDataPack;

import java.time.LocalDate;

public interface ISummaryService {

    ResponseDataPack<BusSummary> summary(LocalDate date);
}
