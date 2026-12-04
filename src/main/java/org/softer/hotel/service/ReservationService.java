package org.softer.hotel.service;

import org.softer.hotel.model.Reservation;
import org.softer.hotel.repository.ReservationRepository;

public class ReservationService {

    private static final String SUCCESS_MESSAGE =
            "El registro ha sido exitoso";

    private static final String INVALID_ROOM_MESSAGE =
            "Ingrese una habitación valida";

    private final ReservationRepository repository;

    public ReservationService(ReservationRepository repository) {
        this.repository = repository;
    }

    public String register(Reservation reservation) {

        if (!isValidRoomNumber(reservation.roomNumber())) {
            return INVALID_ROOM_MESSAGE;
        }

        if (reservation.customerName().codePoints()
                .filter(Character::isLetter).count() < 4) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }

        repository.save(reservation);
        return SUCCESS_MESSAGE;
    }

    private boolean isValidRoomNumber(String roomNumber) {
        return roomNumber.matches("[123][0-9]{2}");
    }
}