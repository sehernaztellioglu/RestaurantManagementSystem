package com.restaurant.reservation.model;

/**
 * Represents the operational status of a restaurant table.
 *
 * <p><b>OOP Pillar — Encapsulation:</b> Restricts table states to a well-defined,
 * type-safe set of values managed exclusively through controlled {@link Table} transitions.</p>
 */
public enum TableStatus {
    AVAILABLE,
    RESERVED,
    OCCUPIED,
    OUT_OF_SERVICE
}
