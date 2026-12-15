package com.restaurant.reservation.model;

/**
 * Represents an exclusive VIP table or private dining room.
 *
 * <p><b>OOP Pillars — Inheritance &amp; Polymorphism:</b> Extends {@link Table} with VIP-specific
 * attributes ({@code minimumSpend}, {@code privateRoom}), restricts access via
 * {@link #requiresVipAccess()}, and calculates a VIP lounge reservation fee.</p>
 */
public class VipTable extends Table {

    private static final double BASE_VIP_FEE = 50.0;
    private static final double PER_GUEST_VIP_FEE = 15.0;

    private double minimumSpend;
    private boolean privateRoom;

    /**
     * Constructs a new {@code VipTable}.
     *
     * @param tableNumber         unique positive table number
     * @param capacity            seating capacity
     * @param locationDescription VIP lounge or private suite description
     * @param minimumSpend        non-negative minimum spend requirement
     * @param privateRoom         whether the table is located in a private room
     */
    public VipTable(int tableNumber, int capacity, String locationDescription, double minimumSpend, boolean privateRoom) {
        super(tableNumber, capacity, locationDescription);
        setMinimumSpend(minimumSpend);
        this.privateRoom = privateRoom;
    }

    public double getMinimumSpend() {
        return minimumSpend;
    }

    /**
     * Updates the minimum spend requirement for this VIP table.
     *
     * <p><b>OOP Pillar — Encapsulation:</b> Rejects negative values.</p>
     *
     * @param minimumSpend non-negative minimum spend amount
     */
    public void setMinimumSpend(double minimumSpend) {
        if (minimumSpend < 0) {
            throw new IllegalArgumentException("Minimum spend cannot be negative.");
        }
        this.minimumSpend = minimumSpend;
    }

    public boolean isPrivateRoom() {
        return privateRoom;
    }

    public void setPrivateRoom(boolean privateRoom) {
        this.privateRoom = privateRoom;
    }

    @Override
    public String getTableType() {
        return "VIP";
    }

    /**
     * Computes the VIP reservation fee ($50.00 base + $15.00 per guest).
     *
     * <p><b>OOP Pillar — Polymorphism:</b> Overrides {@link Table#calculateReservationFee(int)}.</p>
     */
    @Override
    public double calculateReservationFee(int guestCount) {
        validateGuestCount(guestCount);
        return BASE_VIP_FEE + (guestCount * PER_GUEST_VIP_FEE);
    }

    @Override
    public boolean requiresVipAccess() {
        return true;
    }

    @Override
    public String toString() {
        return String.format("%s (Min Spend: $%.2f, Private Room: %s)",
                super.toString(), minimumSpend, privateRoom ? "Yes" : "No");
    }
}
