package com.example.pos.dto;


import java.time.LocalDate;
import java.util.List;

public record ReservationRequest(Long busId,
                                 LocalDate travelDate,
                                 List<Integer> seatNumbers,
                                String passengerFullName,
                                String passengerMobileNumber,
                                 String passengerEmail) {
}
