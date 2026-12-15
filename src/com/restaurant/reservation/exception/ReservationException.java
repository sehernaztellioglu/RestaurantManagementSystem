package com.restaurant.reservation.exception;

/**
 * Custom unchecked exception representing domain and business-rule violations
 * within the Restaurant &amp; Reservation Management module.
 *
 * <p><b>OOP Pillar — Inheritance:</b> Extends {@link RuntimeException} to provide
 * a module-specific exception hierarchy that other modules can catch cleanly.</p>
 */
public class ReservationException extends RuntimeException {

    /**
     * Constructs a new {@code ReservationException} with the specified detail message.
     *
     * @param message descriptive explanation of the business rule violation
     */
    public ReservationException(String message) {
        super(message);
    }

    /**
     * Constructs a new {@code ReservationException} with a detail message and cause.
     *
     * @param message descriptive explanation of the error
     * @param cause   underlying cause of the exception
     */
    public ReservationException(String message, Throwable cause) {
        super(message, cause);
    }
}
