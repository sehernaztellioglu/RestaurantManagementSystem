package com.restaurant.reservation.model;

import com.restaurant.reservation.exception.ReservationException;

/**
 * Abstract base class representing a physical table in a restaurant.
 *
 * <p><b>OOP Pillars — Abstraction &amp; Encapsulation:</b> Implements {@link Reservable}
 * and encapsulates shared table state ({@code tableNumber}, {@code capacity}, {@code status},
 * {@code locationDescription}) with validation and controlled state transitions, while
 * deferring specialized rules ({@link #getTableType()}, {@link #calculateReservationFee(int)},
 * {@link #requiresVipAccess()}) to subclasses.</p>
 */
public abstract class Table implements Reservable {

    private final int tableNumber;
    private int capacity;
    private TableStatus status;
    private String locationDescription;

    /**
     * Constructs a new {@code Table} with validated attributes and initial status {@link TableStatus#AVAILABLE}.
     *
     * @param tableNumber         unique positive table number
     * @param capacity            positive seating capacity
     * @param locationDescription non-blank description of where the table is located
     */
    protected Table(int tableNumber, int capacity, String locationDescription) {
        if (tableNumber <= 0) {
            throw new IllegalArgumentException("Table number must be positive.");
        }
        this.tableNumber = tableNumber;
        setCapacity(capacity);
        setLocationDescription(locationDescription);
        this.status = TableStatus.AVAILABLE;
    }

    @Override
    public int getTableNumber() {
        return tableNumber;
    }

    @Override
    public int getCapacity() {
        return capacity;
    }

    /**
     * Updates the table seating capacity.
     *
     * <p><b>OOP Pillar — Encapsulation:</b> Prevents invalid non-positive capacities.</p>
     *
     * @param capacity new seating capacity (must be &gt; 0)
     */
    public void setCapacity(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Table capacity must be greater than zero.");
        }
        this.capacity = capacity;
    }

    public TableStatus getStatus() {
        return status;
    }

    public String getLocationDescription() {
        return locationDescription;
    }

    /**
     * Updates the table's location description.
     *
     * <p><b>OOP Pillar — Encapsulation:</b> Ensures the description is never null or blank.</p>
     *
     * @param locationDescription non-blank location description
     */
    public void setLocationDescription(String locationDescription) {
        if (locationDescription == null || locationDescription.trim().isEmpty()) {
            throw new IllegalArgumentException("Location description cannot be null or blank.");
        }
        this.locationDescription = locationDescription.trim();
    }

    @Override
    public boolean isAvailable() {
        return status == TableStatus.AVAILABLE;
    }

    /**
     * Indicates whether this table is operational (not {@link TableStatus#OUT_OF_SERVICE}).
     *
     * @return {@code true} if the table can accept reservations
     */
    public boolean isOperational() {
        return status != TableStatus.OUT_OF_SERVICE;
    }

    /**
     * Marks the table as {@link TableStatus#RESERVED} if it is currently available.
     *
     * <p><b>OOP Pillar — Encapsulation:</b> Guards against invalid status changes.</p>
     */
    public void markReserved() {
        if (status == TableStatus.OUT_OF_SERVICE) {
            throw new ReservationException("Table #" + tableNumber + " is out of service and cannot be reserved.");
        }
        if (status == TableStatus.OCCUPIED) {
            throw new ReservationException("Table #" + tableNumber + " is currently occupied.");
        }
        this.status = TableStatus.RESERVED;
    }

    /**
     * Marks the table as {@link TableStatus#OCCUPIED} when guests are seated.
     *
     * <p><b>OOP Pillar — Encapsulation:</b> Prevents seating guests at an out-of-service table.</p>
     */
    public void markOccupied() {
        if (status == TableStatus.OUT_OF_SERVICE) {
            throw new ReservationException("Table #" + tableNumber + " is out of service and cannot be occupied.");
        }
        this.status = TableStatus.OCCUPIED;
    }

    /**
     * Marks the table as {@link TableStatus#AVAILABLE}.
     */
    public void markAvailable() {
        this.status = TableStatus.AVAILABLE;
    }

    /**
     * Marks the table as {@link TableStatus#OUT_OF_SERVICE}.
     *
     * <p><b>OOP Pillar — Encapsulation:</b> Prevents taking an occupied table out of service.</p>
     */
    public void markOutOfService() {
        if (status == TableStatus.OCCUPIED) {
            throw new ReservationException("Cannot mark occupied table #" + tableNumber + " as out of service.");
        }
        this.status = TableStatus.OUT_OF_SERVICE;
    }

    /**
     * Validates that the requested guest count fits within the table's capacity.
     *
     * @param guestCount number of guests
     */
    protected void validateGuestCount(int guestCount) {
        if (guestCount <= 0) {
            throw new IllegalArgumentException("Guest count must be positive.");
        }
        if (guestCount > capacity) {
            throw new ReservationException(
                    "Guest count (" + guestCount + ") exceeds table #" + tableNumber + " capacity (" + capacity + ")."
            );
        }
    }

    /**
     * Indicates whether reserving this table requires VIP customer privileges.
     *
     * <p><b>OOP Pillar — Abstraction &amp; Polymorphism:</b> Overridden by subclasses
     * to define access policies.</p>
     *
     * @return {@code true} if only VIP customers may reserve this table
     */
    public abstract boolean requiresVipAccess();

    @Override
    public String toString() {
        return String.format("Table #%d [%s | Capacity: %d | Status: %s | Location: %s]",
                tableNumber, getTableType(), capacity, status, locationDescription);
    }
}
