package com.example.pos.repository;

import com.example.pos.dto.BusRequest;
import com.example.pos.dto.BusResponse;
import com.example.pos.entity.bus_acttributes.Bus;
import com.example.pos.network.ResponseData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IBusRepository extends JpaRepository<Bus, Long> {
    ResponseData<BusResponse> createBus(BusRequest busRequest);
}


