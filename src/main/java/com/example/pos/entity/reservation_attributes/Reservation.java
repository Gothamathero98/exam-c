package com.example.pos.entity.reservation_attributes;

import com.example.pos.entity.bus_acttributes.Bus;
import com.example.pos.entity.bus_router.BusRoute;
import com.example.pos.entity.capacity_seat.CapacitySeat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "reservation", indexes = @Index(columnList = "travel_date,bus_id"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reservation_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bus_id", nullable = false)
    private Bus bus;

    @ManyToMany
    @JoinTable(name = "reservation_seat",
            joinColumns = @JoinColumn(name = "reservation_id"),
            inverseJoinColumns = @JoinColumn(name = "capacity_seat_id"),
            uniqueConstraints = @UniqueConstraint(columnNames = {"reservation_id", "capacity_seat_id"}))
    @OrderBy("seatNumber")
    private List<CapacitySeat> seats;

    @Column(name = "travel_date", nullable = false)
    private LocalDate travelDate;

    @Column(name="passenger_full_name",nullable = false, length = 150)
    private String passengerFullName;

    @Column(name = "passenger_mobile_number", nullable = false, length = 12)
    private String passengerMobileNumber;

    @Column(name = "passenger_email", length = 254)
    private String passengerEmail;

    @Enumerated(EnumType.STRING)
    @Column(name = "reservation_status", nullable = false, length = 20)
    private ReservationStatus reservationStatus;

    @Column(name = "confirmed_at")
    private LocalDateTime confirmedAt;

    @Column(name = "far_per_seat", nullable = false, precision = 14, scale = 2)
    private BigDecimal farePerSeat;

    @Column(name = "total_amount", nullable = false, precision = 18, scale = 2)
    private BigDecimal totalAmount;

    @Column(name = "reserved", nullable = false, updatable = false)
    private LocalDateTime reservedAt;

    @Column(name = "expires_at", nullable = false, updatable = false)
    private LocalDateTime expiresAt;
}
