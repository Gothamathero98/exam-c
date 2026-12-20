package com.example.pos.entity.capacity_seat;

import com.example.pos.entity.bus_acttributes.Bus;
import com.example.pos.entity.reservation_attributes.ReservationStatus;
import com.example.pos.entity.seat_capacity.SeatCapacity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "capacity_seat", uniqueConstraints = @UniqueConstraint(columnNames = {"capacity_id", "seat_number"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CapacitySeat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "capacity_seat_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "capacity_id", nullable = false)
    private SeatCapacity capacity;

    @Column(name = "seat_number", nullable = false)
    private Integer seatNumber;




}


