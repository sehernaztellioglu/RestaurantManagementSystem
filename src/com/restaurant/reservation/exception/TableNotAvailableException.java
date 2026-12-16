package com.restaurant.reservation.exception;

/**
 * İstenen masa sistemde yoksa veya müsait değilse (rezerve/dolu) fırlatılır.
 * OOP: Inheritance (ReservationException sınıfından kalıtım alır).
 */
public class TableNotAvailableException extends ReservationException {

    public TableNotAvailableException(String message) {
        super(message);
    }
}
