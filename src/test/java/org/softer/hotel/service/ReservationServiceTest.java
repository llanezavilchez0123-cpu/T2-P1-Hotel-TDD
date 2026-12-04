package org.softer.hotel.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.softer.hotel.model.Reservation;
import org.softer.hotel.repository.ReservationRepository;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReservationServiceTest {

    @Mock
    private ReservationRepository repository;

    @InjectMocks
    private ReservationService service;

    @Test
    void shouldRegisterReservationWithValidData() {

        Reservation reservation = new Reservation(
                "205",
                "Llaneza",
                LocalDate.now().plusDays(1)
        );

        String result = service.register(reservation);

        assertEquals("El registro ha sido exitoso", result);
        verify(repository).save(reservation);
    }
    @Test
    void shouldRejectReservationWithInvalidRoomNumber() {

        Reservation reservation = new Reservation(
                "405",
                "Llaneza",
                LocalDate.now().plusDays(1)
        );

        String result = service.register(reservation);

        assertEquals("Ingrese una habitación valida", result);
        verify(repository, never()).save(any());
    }
    @Test
    void shouldRejectReservationWithInvalidCustomerName() {

        Reservation reservation = new Reservation(
                "205",
                "Ana",
                LocalDate.now().plusDays(1)
        );

        String result = service.register(reservation);

        assertEquals(
                "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                result
        );

        verify(repository, never()).save(any());
    }
    @Test
    void shouldRejectReservationWithInvalidDate() {

        Reservation reservation = new Reservation(
                "205",
                "Llaneza",
                LocalDate.now().minusDays(1)
        );

        String result = service.register(reservation);

        assertEquals("Debe ingresar una fecha valida", result);
        verify(repository, never()).save(any());
    }
    @Test
    void shouldRejectReservationWithEmptyFields() {

        LocalDate tomorrow = LocalDate.now().plusDays(1);

        Reservation[] reservations = {
                new Reservation("", "Llaneza", tomorrow),
                new Reservation("205", "", tomorrow),
                new Reservation("205", "Llaneza", null)
        };

        for (Reservation reservation : reservations) {

            String result = service.register(reservation);

            assertEquals("Debe ingresar los datos requeridos", result);
        }

        verify(repository, never()).save(any());
    }
}