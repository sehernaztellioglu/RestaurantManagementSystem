package com.restaurant.reservation.model;

/**
 * Represents an outdoor patio or terrace dining table.
 *
 * <p><b>OOP Pillars — Inheritance &amp; Polymorphism:</b> Extends {@link Table} with outdoor
 * amenities ({@code hasHeater}, {@code covered}) and overrides {@link #calculateReservationFee(int)}
 * to apply a per-guest terrace deposit.</p>
 */
public class OutdoorTable extends Table {

    private static final double PER_GUEST_DEPOSIT = 5.0;

    private boolean hasHeater;
    private boolean covered;

    /**
     * Constructs a new {@code OutdoorTable}.
     *
     * @param tableNumber         unique positive table number
     * @param capacity            seating capacity
     * @param locationDescription terrace or garden location description
     * @param hasHeater           whether an outdoor heater is available
     * @param covered             whether the table has overhead cover
     */
    public OutdoorTable(int tableNumber, int capacity, String locationDescription, boolean hasHeater, boolean covered) {
        super(tableNumber, capacity, locationDescription);
        this.hasHeater = hasHeater;
        this.covered = covered;
    }

    public boolean hasHeater() {
        return hasHeater;
    }

    public void setHasHeater(boolean hasHeater) {
        this.hasHeater = hasHeater;
    }

    public boolean isCovered() {
        return covered;
    }

    public void setCovered(boolean covered) {
        this.covered = covered;
    }

    @Override
    public String getTableType() {
        return "Outdoor";
    }

    /**
     * Computes the outdoor reservation deposit ($5.00 per guest).
     *
     * <p><b>OOP Pillar — Polymorphism:</b> Overrides {@link Table#calculateReservationFee(int)}.</p>
     */
    @Override
    public double calculateReservationFee(int guestCount) {
        validateGuestCount(guestCount);
        return guestCount * PER_GUEST_DEPOSIT;
    }

    @Override
    public boolean requiresVipAccess() {
        return false;
    }

    @Override
    public String toString() {
        return String.format("%s (Heater: %s, Covered: %s)",
                super.toString(), hasHeater ? "Yes" : "No", covered ? "Yes" : "No");
    }
}
