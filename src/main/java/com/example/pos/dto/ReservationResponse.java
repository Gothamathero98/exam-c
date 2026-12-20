package com.example.pos.dto;

import com.example.pos.entity.reservation_attributes.ReservationStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record ReservationResponse (Long reservationId,
                                   Long busId,
                                   LocalDate travelDate,
                                   List<Integer> seatNumbers,
                                  String passengerFullName,
                                   String passengerMobileNumber,
                                   String passengerEmail,
                                  ReservationStatus reservationStatus,
                                   BigDecimal farePerSeat,
                                   BigDecimal totalAmount,
                                  LocalDateTime reservedAt,
                                   LocalDateTime expiresAt,
                                   LocalDateTime confirmedAt){
}
