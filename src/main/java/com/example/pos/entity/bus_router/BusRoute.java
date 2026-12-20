package com.example.pos.entity.bus_router;

import com.example.pos.entity.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "bus_route")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BusRoute {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "route_id")
    private Long Id;

    @Column(name="route_code", nullable = false, unique = true, length = 30)
    private String routeCode;

    @Column(name = "origin", nullable = false, length = 100)
    private String origin;


    @Column(name = "destination", nullable = false,length = 100)
    private String destination;

    @Column(name = "fare_per_seat", nullable = false,precision = 14,scale = 2)
    private BigDecimal farePerSeat;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private Status status;






}
