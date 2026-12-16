package com.restaurant.reservation.model;

/**
 * Bir rezervasyonun yaşam döngüsündeki geçerli durumları tanımlar.
 * OOP: Encapsulation (rezervasyonun yalnızca geçerli durumlarda olmasını sağlar).
 */
public enum ReservationStatus {
    ACTIVE,
    COMPLETED,
    CANCELLED
}
