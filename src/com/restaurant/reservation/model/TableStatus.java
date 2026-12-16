package com.restaurant.reservation.model;

/**
 * Bir restoran masasının alabileceği geçerli durumları tanımlar.
 * OOP: Encapsulation (masanın yalnızca geçerli durumlarda olmasını sağlar).
 */
public enum TableStatus {
    AVAILABLE,
    RESERVED,
    OCCUPIED
}
