package com.example.pos.mapper;

import com.example.pos.dto.*;
import com.example.pos.entity.Status;
import com.example.pos.entity.bus_acttributes.Bus;
import com.example.pos.entity.bus_router.BusRoute;
import com.example.pos.entity.capacity_seat.CapacitySeat;
import com.example.pos.entity.reservation_attributes.Reservation;
import com.example.pos.entity.seat_capacity.SeatCapacity;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class BusMapper {


    public BusRoute toDto(RouteRequest routeRequest) {
        BusRoute busRoute = new BusRoute();

        busRoute.setRouteCode(routeRequest.routeCode());
        busRoute.setOrigin(routeRequest.origin());
        busRoute.setDestination(routeRequest.destination());
        busRoute.setFarePerSeat(routeRequest.farePerSeat());
        busRoute.setStatus(routeRequest.status());

        return busRoute;
    }

    public RouteResponse toDto(BusRoute busRoute) {
        return new RouteResponse(busRoute.getId(),
                busRoute.getRouteCode(),
                busRoute.getOrigin(),
                busRoute.getDestination(),
                busRoute.getFarePerSeat(),
                busRoute.getStatus());
    }

    public Bus toDao(BusRequest busRequest, BusRoute busRoute) {
        Bus bus = new Bus();

        bus.setRegistrationNumber(busRequest.registrationNumber().strip());
        bus.setRoute(busRoute);
        bus.setDepartureTime(LocalDateTime.from(busRequest.departureTime()));
        bus.setStatus(busRequest.status() == null ? Status.ACTIVE : busRequest.status());

        SeatCapacity capacity = new SeatCapacity();

        capacity.setCapacityCode(bus.getRegistrationNumber());
        capacity.setCapacityName(busRequest.capacity() + " seats");
        capacity.setTotalSeats(busRequest.capacity());
        bus.setCapacity(capacity);
        return bus;
    }

    public BusResponse toDto(Bus bus) {
        return new BusResponse(bus.getId(),
                bus.getRegistrationNumber(),
                bus.getRoute().getId(),
                bus.getCapacity().getTotalSeats(),
                bus.getDepartureTime().toLocalTime(),
                bus.getStatus());
    }

    public Reservation toDao(ReservationRequest reservationRequest, Bus bus, List<CapacitySeat> capacitySeatList) {
        Reservation reservation = new Reservation();
        reservation.setBus(bus);
        reservation.setTravelDate(reservationRequest.travelDate());
        reservation.setPassengerFullName(reservationRequest.passengerFullName().strip());
        reservation.setPassengerMobileNumber(reservationRequest.passengerMobileNumber().strip());
        reservation.setPassengerEmail(reservationRequest.passengerEmail());
        reservation.setSeats(new ArrayList<>(capacitySeatList));
        return reservation;
    }

    public ReservationResponse toDto(Reservation r) {
        return new ReservationResponse(r.getId(), r.getBus().getId(), r.getTravelDate(),
                r.getSeats().stream().map(CapacitySeat::getSeatNumber).toList(),
                r.getPassengerFullName(), r.getPassengerMobileNumber(), r.getPassengerEmail(),
                r.getReservationStatus(), r.getFarePerSeat(), r.getTotalAmount(),
                r.getReservedAt(), r.getExpiresAt(), r.getConfirmedAt());
    }



}
