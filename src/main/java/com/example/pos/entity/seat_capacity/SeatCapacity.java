package com.example.pos.entity.seat_capacity;


import com.example.pos.entity.capacity_seat.CapacitySeat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "seat_capacity")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SeatCapacity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "capacity_id")
    private Long id;

    @Column(name = "capacity_code", nullable = false, unique = true, length = 30)
    private String capacityCode;

    @Column(name = "capacity_name", length = 100)
    private String capacityName;

    @Column(name = "total_seats", nullable = false)
    private Integer totalSeats;

    @OneToMany(mappedBy = "capacity", cascade = CascadeType.PERSIST)
    @OrderBy("seatNumber")
    private List<CapacitySeat> seats = new ArrayList<>();



}
