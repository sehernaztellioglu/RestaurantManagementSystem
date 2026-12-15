package com.restaurant.reservation.model;

/**
 * Defines the contract for any seating unit that can be reserved in a restaurant.
 *
 * <p><b>OOP Pillar — Abstraction:</b> Exposes essential reservation operations
 * (identification, capacity, availability, type, and fee calculation) while hiding
 * concrete table implementations.</p>
 */
public interface Reservable {

    /**
     * Returns the unique table number within the restaurant.
     *
     * @return positive table number
     */
    int getTableNumber();

    /**
     * Returns the maximum number of guests this seating unit can accommodate.
     *
     * @return positive seating capacity
     */
    int getCapacity();

    /**
     * Checks whether this seating unit is currently available for immediate use
     * (not occupied or out of service).
     *
     * @return {@code true} if available, {@code false} otherwise
     */
    boolean isAvailable();

    /**
     * Returns a human-readable category name for this seating unit.
     *
     * @return table type label (e.g., "Standard", "Outdoor", "VIP")
     */
    String getTableType();

    /**
     * Calculates the base reservation deposit/fee for the given number of guests.
     *
     * <p><b>OOP Pillar — Polymorphism:</b> Each concrete implementation computes
     * fees according to its own pricing policy.</p>
     *
     * @param guestCount number of guests for the reservation
     * @return non-negative base reservation fee
     */
    double calculateReservationFee(int guestCount);
}
