package com.example.pos.repository;

import com.example.pos.entity.reservation_attributes.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {
}
