package org.softer.hotel.service;

import org.softer.hotel.model.Reservation;
import org.softer.hotel.repository.ReservationRepository;

import java.time.LocalDate;

public class ReservationService {

    private static final String SUCCESS_MESSAGE =
            "El registro ha sido exitoso";

    private static final String INVALID_ROOM_MESSAGE =
            "Ingrese una habitación valida";

    private static final String INVALID_NAME_MESSAGE =
            "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";

    private static final String INVALID_DATE_MESSAGE =
            "Debe ingresar una fecha valida";

    private static final String REQUIRED_FIELDS_MESSAGE =
            "Debe ingresar los datos requeridos";

    private final ReservationRepository repository;

    public ReservationService(ReservationRepository repository) {
        this.repository = repository;
    }

    public String register(Reservation reservation) {

        if (hasEmptyFields(reservation)) {
            return REQUIRED_FIELDS_MESSAGE;
        }

        if (!isValidRoomNumber(reservation.roomNumber())) {
            return INVALID_ROOM_MESSAGE;
        }

        if (!isValidCustomerName(reservation.customerName())) {
            return INVALID_NAME_MESSAGE;
        }

        if (!isValidReservationDate(reservation.reservationDate())) {
            return INVALID_DATE_MESSAGE;
        }

        repository.save(reservation);
        return SUCCESS_MESSAGE;
    }

    private boolean hasEmptyFields(Reservation reservation) {
        return reservation == null
                || reservation.roomNumber() == null
                || reservation.roomNumber().isBlank()
                || reservation.customerName() == null
                || reservation.customerName().isBlank()
                || reservation.reservationDate() == null;
    }

    private boolean isValidRoomNumber(String roomNumber) {
        return roomNumber.matches("[123][0-9]{2}");
    }

    private boolean isValidCustomerName(String customerName) {
        return customerName.codePoints()
                .filter(Character::isLetter).count() >= 4;
    }

    private boolean isValidReservationDate(LocalDate reservationDate) {
        return reservationDate.isAfter(LocalDate.now());
    }
}