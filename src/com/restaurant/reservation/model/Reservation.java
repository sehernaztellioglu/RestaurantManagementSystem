package com.restaurant.reservation.model;

import com.restaurant.reservation.exception.ReservationException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a table reservation linking a {@link Customer} and a {@link Table}
 * for a specific date, time, and duration.
 *
 * <p><b>OOP Pillars — Encapsulation &amp; Polymorphism:</b> Encapsulates reservation
 * fields and enforces strict lifecycle transitions ({@code PENDING -> CONFIRMED -> SEATED -> COMPLETED},
 * or {@code CANCELLED}). Operates polymorphically on base {@link Customer} and {@link Table}
 * references to compute the final discounted reservation fee at runtime.</p>
 */
public class Reservation {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final String reservationId;
    private final Customer customer;
    private final Table table;
    private final LocalDateTime reservationTime;
    private final int durationMinutes;
    private final int guestCount;
    private final double reservationFee;
    private final String specialRequests;
    private ReservationStatus status;

    /**
     * Constructs a new {@code Reservation} in {@link ReservationStatus#PENDING} state
     * and calculates the final fee polymorphically from the runtime {@code table} and {@code customer}.
     *
     * @param reservationId   unique non-blank reservation identifier
     * @param customer        non-null customer making the reservation
     * @param table           non-null target table
     * @param reservationTime non-null start date and time
     * @param durationMinutes positive duration in minutes
     * @param guestCount      positive guest count within table capacity
     * @param specialRequests optional notes or dietary requests
     */
    public Reservation(String reservationId, Customer customer, Table table,
                       LocalDateTime reservationTime, int durationMinutes,
                       int guestCount, String specialRequests) {
        if (reservationId == null || reservationId.trim().isEmpty()) {
            throw new IllegalArgumentException("Reservation ID cannot be null or blank.");
        }
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }
        if (table == null) {
            throw new IllegalArgumentException("Table cannot be null.");
        }
        if (reservationTime == null) {
            throw new IllegalArgumentException("Reservation time cannot be null.");
        }
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Duration must be greater than zero minutes.");
        }
        if (guestCount <= 0 || guestCount > table.getCapacity()) {
            throw new ReservationException(
                    "Invalid guest count (" + guestCount + ") for table #" + table.getTableNumber()
                            + " (capacity: " + table.getCapacity() + ")."
            );
        }

        this.reservationId = reservationId.trim();
        this.customer = customer;
        this.table = table;
        this.reservationTime = reservationTime;
        this.durationMinutes = durationMinutes;
        this.guestCount = guestCount;
        this.specialRequests = specialRequests == null ? "" : specialRequests.trim();
        this.status = ReservationStatus.PENDING;

        // Polymorphic dispatch: runtime types of Table and Customer determine the final fee.
        double baseFee = table.calculateReservationFee(guestCount);
        double discount = customer.getDiscountRate();
        this.reservationFee = Math.round(baseFee * (1.0 - discount) * 100.0) / 100.0;
    }

    public String getReservationId() {
        return reservationId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Table getTable() {
        return table;
    }

    public LocalDateTime getReservationTime() {
        return reservationTime;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public LocalDateTime getEndTime() {
        return reservationTime.plusMinutes(durationMinutes);
    }

    public int getGuestCount() {
        return guestCount;
    }

    public double getReservationFee() {
        return reservationFee;
    }

    public String getSpecialRequests() {
        return specialRequests;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    /**
     * Checks whether this reservation is still active (occupying a time slot).
     *
     * @return {@code true} if status is PENDING, CONFIRMED, or SEATED
     */
    public boolean isActive() {
        return status == ReservationStatus.PENDING
                || status == ReservationStatus.CONFIRMED
                || status == ReservationStatus.SEATED;
    }

    /**
     * Checks whether this reservation's time window overlaps with the given interval.
     *
     * @param start           proposed start date-time
     * @param durationMinutes proposed duration in minutes
     * @return {@code true} if the two intervals overlap
     */
    public boolean overlapsWith(LocalDateTime start, int durationMinutes) {
        LocalDateTime otherEnd = start.plusMinutes(durationMinutes);
        return reservationTime.isBefore(otherEnd) && start.isBefore(getEndTime());
    }

    /**
     * Transitions the reservation from {@link ReservationStatus#PENDING} to {@link ReservationStatus#CONFIRMED}.
     *
     * <p><b>OOP Pillar — Encapsulation:</b> Guards against invalid lifecycle transitions.</p>
     */
    public void confirm() {
        if (status != ReservationStatus.PENDING) {
            throw new ReservationException("Only PENDING reservations can be confirmed. Current status: " + status);
        }
        this.status = ReservationStatus.CONFIRMED;
    }

    /**
     * Transitions the reservation from {@link ReservationStatus#CONFIRMED} to {@link ReservationStatus#SEATED}.
     *
     * <p><b>OOP Pillar — Encapsulation:</b> Ensures guests are only seated after confirmation.</p>
     */
    public void seat() {
        if (status != ReservationStatus.CONFIRMED) {
            throw new ReservationException("Only CONFIRMED reservations can be checked in. Current status: " + status);
        }
        this.status = ReservationStatus.SEATED;
    }

    /**
     * Transitions the reservation from {@link ReservationStatus#SEATED} to {@link ReservationStatus#COMPLETED}.
     *
     * <p><b>OOP Pillar — Encapsulation:</b> Ensures only seated reservations can be completed.</p>
     */
    public void complete() {
        if (status != ReservationStatus.SEATED) {
            throw new ReservationException("Only SEATED reservations can be completed. Current status: " + status);
        }
        this.status = ReservationStatus.COMPLETED;
    }

    /**
     * Cancels a {@link ReservationStatus#PENDING} or {@link ReservationStatus#CONFIRMED} reservation.
     *
     * <p><b>OOP Pillar — Encapsulation:</b> Prevents cancelling seated, completed, or already cancelled reservations.</p>
     */
    public void cancel() {
        if (status == ReservationStatus.COMPLETED || status == ReservationStatus.SEATED) {
            throw new ReservationException("Cannot cancel a reservation with status: " + status);
        }
        if (status == ReservationStatus.CANCELLED) {
            throw new ReservationException("Reservation " + reservationId + " is already cancelled.");
        }
        this.status = ReservationStatus.CANCELLED;
    }

    @Override
    public String toString() {
        return String.format("Reservation[%s | %s | Table #%d (%s) | %s - %s | Guests: %d | Fee: $%.2f | Status: %s%s]",
                reservationId,
                customer.getFullName(),
                table.getTableNumber(),
                table.getTableType(),
                reservationTime.format(FORMATTER),
                getEndTime().toLocalTime(),
                guestCount,
                reservationFee,
                status,
                specialRequests.isEmpty() ? "" : " | Notes: " + specialRequests);
    }
}
