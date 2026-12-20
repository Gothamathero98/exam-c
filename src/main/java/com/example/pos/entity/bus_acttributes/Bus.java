package com.example.pos.entity.bus_acttributes;

import com.example.pos.entity.Status;
import com.example.pos.entity.bus_router.BusRoute;
import com.example.pos.entity.seat_capacity.SeatCapacity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "bus_attribute")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "bus_id")
    private Long Id;

    @Column(name =  "registration_number", nullable = false, unique = true,length = 20)
    private String registrationNumber;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "route_id", nullable = false)
    private BusRoute route;

    @ManyToOne(fetch = FetchType.LAZY, optional = false, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "capacity_id", nullable = false)
    private SeatCapacity capacity;

    @Column(name =" departure_time")
    private LocalDateTime departureTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Status status;




}
