package org.softer.hotel.repository;

import org.softer.hotel.model.Reservation;

public interface ReservationRepository {

    void save(Reservation reservation);
}