package com.restaurant.reservation.model;

/**
 * Represents a standard indoor dining table.
 *
 * <p><b>OOP Pillars — Inheritance &amp; Polymorphism:</b> Extends {@link Table} to inherit
 * core table management while overriding {@link #getTableType()}, {@link #calculateReservationFee(int)},
 * and {@link #requiresVipAccess()} with standard indoor dining rules (free reservation, open to all customers).</p>
 */
public class StandardTable extends Table {

    private boolean nearWindow;

    /**
     * Constructs a new {@code StandardTable}.
     *
     * @param tableNumber         unique positive table number
     * @param capacity            seating capacity
     * @param locationDescription indoor location description
     * @param nearWindow          whether the table is positioned next to a window
     */
    public StandardTable(int tableNumber, int capacity, String locationDescription, boolean nearWindow) {
        super(tableNumber, capacity, locationDescription);
        this.nearWindow = nearWindow;
    }

    public boolean isNearWindow() {
        return nearWindow;
    }

    public void setNearWindow(boolean nearWindow) {
        this.nearWindow = nearWindow;
    }

    @Override
    public String getTableType() {
        return "Standard";
    }

    /**
     * Standard indoor tables do not charge a reservation deposit.
     *
     * <p><b>OOP Pillar — Polymorphism:</b> Overrides {@link Table#calculateReservationFee(int)}.</p>
     */
    @Override
    public double calculateReservationFee(int guestCount) {
        validateGuestCount(guestCount);
        return 0.0;
    }

    @Override
    public boolean requiresVipAccess() {
        return false;
    }

    @Override
    public String toString() {
        return super.toString() + (nearWindow ? " (Window Seat)" : "");
    }
}
