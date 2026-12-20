package com.example.pos.service.summary_service;

import com.example.pos.dto.BusSummary;
import com.example.pos.network.ResponseDataPack;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class SummaryService implements ISummaryService{
    @Override
    public ResponseDataPack<BusSummary> summary(LocalDate date) {
        return null;
    }
}
