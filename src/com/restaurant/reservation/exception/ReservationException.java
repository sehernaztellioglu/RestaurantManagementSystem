package com.restaurant.reservation.exception;

/**
 * Rezervasyon modülündeki tüm özel hataların temel üst sınıfıdır.
 * OOP: Inheritance (RuntimeException sınıfından kalıtım alır).
 */
public class ReservationException extends RuntimeException {

    public ReservationException(String message) {
        super(message);
    }
}
