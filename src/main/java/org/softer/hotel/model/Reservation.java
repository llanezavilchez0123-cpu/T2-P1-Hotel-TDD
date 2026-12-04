package org.softer.hotel.model;

import java.time.LocalDate;

public record Reservation(
        String roomNumber,
        String customerName,
        LocalDate reservationDate
) {
}