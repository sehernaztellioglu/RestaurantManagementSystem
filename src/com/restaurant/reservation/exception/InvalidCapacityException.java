package com.restaurant.reservation.exception;

/**
 * Kişi sayısı geçersizse (0 veya negatif) ya da masa kapasitesini aşarsa fırlatılır.
 * OOP: Inheritance (ReservationException sınıfından kalıtım alır).
 */
public class InvalidCapacityException extends ReservationException {

    public InvalidCapacityException(String message) {
        super(message);
    }
}
