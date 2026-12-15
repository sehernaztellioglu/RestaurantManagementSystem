package com.restaurant.reservation.model;

/**
 * Represents the lifecycle state of a {@link Reservation}.
 *
 * <p><b>OOP Pillar — Encapsulation:</b> Constrains reservation transitions to valid
 * lifecycle states enforced by {@link Reservation} business methods.</p>
 */
public enum ReservationStatus {
    PENDING,
    CONFIRMED,
    SEATED,
    COMPLETED,
    CANCELLED
}
