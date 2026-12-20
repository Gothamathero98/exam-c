package com.example.pos.repository;

import com.example.pos.entity.bus_router.BusRoute;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IBusRouteRepository extends JpaRepository<BusRoute, Long> {

}
