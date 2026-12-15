package com.restaurant.reservation.service;

import com.restaurant.reservation.exception.ReservationException;
import com.restaurant.reservation.model.Customer;
import com.restaurant.reservation.model.RegularCustomer;
import com.restaurant.reservation.model.Reservation;
import com.restaurant.reservation.model.ReservationStatus;
import com.restaurant.reservation.model.Restaurant;
import com.restaurant.reservation.model.Table;
import com.restaurant.reservation.model.TableStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Primary public service facade for managing a {@link Restaurant}, its {@link Customer} registry,
 * {@link Table} availability, and {@link Reservation} lifecycle.
 *
 * <p><b>OOP Pillars — Encapsulation &amp; Polymorphism:</b> Encapsulates internal registries and
 * enforces all business rules (operating hours, capacity, VIP access, and time-slot conflicts).
 * Operates polymorphically on {@link Table}, {@link Customer}, and {@link ReservationNotifier}
 * abstractions, exposing clean {@code public} APIs ready for integration with other modules.</p>
 */
public class ReservationManager {

    private final Restaurant restaurant;
    private final Map<String, Customer> customers;
    private final Map<String, Reservation> reservations;
    private final List<ReservationNotifier> notifiers;
    private int nextReservationSequence;

    /**
     * Constructs a new {@code ReservationManager} for the specified restaurant.
     *
     * @param restaurant non-null restaurant instance to manage
     */
    public ReservationManager(Restaurant restaurant) {
        if (restaurant == null) {
            throw new IllegalArgumentException("Restaurant cannot be null.");
        }
        this.restaurant = restaurant;
        this.customers = new LinkedHashMap<>();
        this.reservations = new LinkedHashMap<>();
        this.notifiers = new ArrayList<>();
        this.nextReservationSequence = 1001;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    /**
     * Registers a notification channel to receive reservation lifecycle updates.
     *
     * <p><b>OOP Pillar — Polymorphism:</b> Accepts any {@link ReservationNotifier} implementation.</p>
     *
     * @param notifier non-null notifier implementation
     */
    public void addNotifier(ReservationNotifier notifier) {
        if (notifier == null) {
            throw new IllegalArgumentException("Notifier cannot be null.");
        }
        notifiers.add(notifier);
    }

    /**
     * Adds a table to the managed restaurant.
     *
     * <p><b>OOP Pillar — Polymorphism:</b> Accepts any concrete {@link Table} subclass.</p>
     *
     * @param table non-null table to add
     */
    public void addTable(Table table) {
        restaurant.addTable(table);
    }

    /**
     * Registers a customer in the reservation system.
     *
     * <p><b>OOP Pillar — Polymorphism:</b> Accepts any concrete {@link Customer} subclass.</p>
     *
     * @param customer non-null customer to register
     */
    public void registerCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }
        if (customers.containsKey(customer.getCustomerId())) {
            throw new ReservationException("Customer ID already registered: " + customer.getCustomerId());
        }
        customers.put(customer.getCustomerId(), customer);
    }

    /**
     * Finds a registered customer by ID.
     *
     * @param customerId customer identifier
     * @return {@link Optional} containing the customer, or empty if not found
     */
    public Optional<Customer> findCustomerById(String customerId) {
        return Optional.ofNullable(customers.get(customerId));
    }

    /**
     * Returns an unmodifiable list of all registered customers.
     *
     * <p><b>OOP Pillar — Encapsulation:</b> Protects internal customer map from external mutation.</p>
     *
     * @return unmodifiable list of customers
     */
    public List<Customer> getAllCustomers() {
        return Collections.unmodifiableList(new ArrayList<>(customers.values()));
    }

    /**
     * Finds a reservation by its unique ID.
     *
     * @param reservationId reservation identifier
     * @return {@link Optional} containing the reservation, or empty if not found
     */
    public Optional<Reservation> findReservationById(String reservationId) {
        return Optional.ofNullable(reservations.get(reservationId));
    }

    /**
     * Finds all operational tables that can accommodate {@code guestCount} guests
     * without conflicting with any active reservation in the requested time window.
     *
     * @param dateTime        proposed reservation start date-time
     * @param durationMinutes proposed duration in minutes
     * @param guestCount      number of guests
     * @return unmodifiable list of available tables matching the criteria
     */
    public List<Table> findAvailableTables(LocalDateTime dateTime, int durationMinutes, int guestCount) {
        if (dateTime == null || durationMinutes <= 0 || guestCount <= 0) {
            throw new IllegalArgumentException("Date/time, duration, and guest count must be valid and positive.");
        }
        if (!restaurant.isWithinOperatingHours(dateTime, durationMinutes)) {
            return Collections.emptyList();
        }

        List<Table> available = new ArrayList<>();
        for (Table table : restaurant.getTables()) {
            if (table.isOperational()
                    && table.getCapacity() >= guestCount
                    && !hasConflictingReservation(table.getTableNumber(), dateTime, durationMinutes)) {
                available.add(table);
            }
        }
        return Collections.unmodifiableList(available);
    }

    /**
     * Creates a new {@link Reservation} after validating customer registration, table existence,
     * operating hours, capacity, VIP access privileges, and time-slot availability.
     *
     * @param customerId      ID of a registered customer
     * @param tableNumber     target table number
     * @param dateTime        reservation start date-time
     * @param durationMinutes reservation duration in minutes
     * @param guestCount      number of guests
     * @param specialRequests optional special requests
     * @return newly created {@link Reservation} in {@link ReservationStatus#PENDING} state
     */
    public Reservation createReservation(String customerId, int tableNumber,
                                         LocalDateTime dateTime, int durationMinutes,
                                         int guestCount, String specialRequests) {
        Customer customer = customers.get(customerId);
        if (customer == null) {
            throw new ReservationException("Customer not found: " + customerId);
        }

        Table table = restaurant.findTableByNumber(tableNumber)
                .orElseThrow(() -> new ReservationException("Table #" + tableNumber + " not found."));

        if (!table.isOperational()) {
            throw new ReservationException("Table #" + tableNumber + " is currently out of service.");
        }

        if (!restaurant.isWithinOperatingHours(dateTime, durationMinutes)) {
            throw new ReservationException(
                    "Requested time is outside " + restaurant.getName() + " operating hours ("
                            + restaurant.getOpeningTime() + " - " + restaurant.getClosingTime() + ")."
            );
        }

        if (guestCount <= 0 || guestCount > table.getCapacity()) {
            throw new ReservationException(
                    "Guest count (" + guestCount + ") exceeds capacity of Table #" + tableNumber
                            + " (" + table.getCapacity() + ")."
            );
        }

        // Polymorphic access control: Table#requiresVipAccess() vs Customer#hasVipAccess().
        if (table.requiresVipAccess() && !customer.hasVipAccess()) {
            throw new ReservationException(
                    "Access denied: Table #" + tableNumber + " (" + table.getTableType()
                            + ") requires VIP membership."
            );
        }

        if (hasConflictingReservation(tableNumber, dateTime, durationMinutes)) {
            throw new ReservationException(
                    "Table #" + tableNumber + " is already booked during the requested time slot."
            );
        }

        String reservationId = "RES-" + (nextReservationSequence++);
        Reservation reservation = new Reservation(
                reservationId, customer, table, dateTime, durationMinutes, guestCount, specialRequests
        );
        reservations.put(reservationId, reservation);

        notifyCustomer(customer, String.format(
                "Reservation %s created for Table #%d (%s) at %s. Fee: $%.2f (Status: PENDING).",
                reservationId, tableNumber, table.getTableType(), dateTime, reservation.getReservationFee()
        ));

        return reservation;
    }

    /**
     * Confirms a pending reservation, updates the table status if currently available,
     * and notifies the customer.
     *
     * @param reservationId ID of the reservation to confirm
     */
    public void confirmReservation(String reservationId) {
        Reservation reservation = getRequiredReservation(reservationId);
        reservation.confirm();

        Table table = reservation.getTable();
        if (table.getStatus() == TableStatus.AVAILABLE) {
            table.markReserved();
        }

        notifyCustomer(reservation.getCustomer(),
                "Reservation " + reservationId + " for Table #" + table.getTableNumber() + " is CONFIRMED.");
    }

    /**
     * Checks in guests for a confirmed reservation, marking the reservation as {@code SEATED}
     * and the table as {@code OCCUPIED}.
     *
     * @param reservationId ID of the reservation to check in
     */
    public void checkInReservation(String reservationId) {
        Reservation reservation = getRequiredReservation(reservationId);
        reservation.seat();
        reservation.getTable().markOccupied();
    }

    /**
     * Completes a seated reservation, releases the table, and increments loyalty visits
     * if the customer is a {@link RegularCustomer}.
     *
     * @param reservationId ID of the reservation to complete
     */
    public void completeReservation(String reservationId) {
        Reservation reservation = getRequiredReservation(reservationId);
        reservation.complete();

        Table table = reservation.getTable();
        if (hasOtherConfirmedReservation(table.getTableNumber(), reservationId)) {
            table.markReserved();
        } else {
            table.markAvailable();
        }

        if (reservation.getCustomer() instanceof RegularCustomer) {
            ((RegularCustomer) reservation.getCustomer()).incrementVisitCount();
        }

        notifyCustomer(reservation.getCustomer(),
                "Thank you for dining at " + restaurant.getName() + "! Reservation " + reservationId + " is COMPLETED.");
    }

    /**
     * Cancels a pending or confirmed reservation, updates table availability if no other
     * confirmed booking holds it, and notifies the customer.
     *
     * @param reservationId ID of the reservation to cancel
     */
    public void cancelReservation(String reservationId) {
        Reservation reservation = getRequiredReservation(reservationId);
        reservation.cancel();

        Table table = reservation.getTable();
        if (table.getStatus() == TableStatus.RESERVED
                && !hasOtherConfirmedReservation(table.getTableNumber(), reservationId)) {
            table.markAvailable();
        }

        notifyCustomer(reservation.getCustomer(),
                "Reservation " + reservationId + " for Table #" + table.getTableNumber() + " has been CANCELLED.");
    }

    /**
     * Returns all reservations belonging to a specific customer.
     *
     * @param customerId customer identifier
     * @return unmodifiable list of matching reservations
     */
    public List<Reservation> getReservationsByCustomer(String customerId) {
        List<Reservation> result = new ArrayList<>();
        for (Reservation reservation : reservations.values()) {
            if (reservation.getCustomer().getCustomerId().equals(customerId)) {
                result.add(reservation);
            }
        }
        return Collections.unmodifiableList(result);
    }

    /**
     * Returns all reservations scheduled for a specific calendar date.
     *
     * @param date target date
     * @return unmodifiable list of matching reservations
     */
    public List<Reservation> getReservationsByDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null.");
        }
        List<Reservation> result = new ArrayList<>();
        for (Reservation reservation : reservations.values()) {
            if (reservation.getReservationTime().toLocalDate().equals(date)) {
                result.add(reservation);
            }
        }
        return Collections.unmodifiableList(result);
    }

    /**
     * Returns all currently active reservations (PENDING, CONFIRMED, or SEATED).
     *
     * @return unmodifiable list of active reservations
     */
    public List<Reservation> getActiveReservations() {
        List<Reservation> result = new ArrayList<>();
        for (Reservation reservation : reservations.values()) {
            if (reservation.isActive()) {
                result.add(reservation);
            }
        }
        return Collections.unmodifiableList(result);
    }

    /**
     * Prints a formatted summary of the restaurant, its tables, registered customers, and reservations.
     */
    public void printRestaurantSummary() {
        System.out.println("============================================================");
        System.out.println("RESTAURANT SUMMARY: " + restaurant);
        System.out.println("------------------------------------------------------------");
        System.out.println("Tables (" + restaurant.getTables().size() + "):");
        for (Table table : restaurant.getTables()) {
            System.out.println("  - " + table);
        }
        System.out.println("Customers (" + customers.size() + "):");
        for (Customer customer : customers.values()) {
            System.out.println("  - " + customer.getSummary());
        }
        System.out.println("Reservations (" + reservations.size() + " total, "
                + getActiveReservations().size() + " active):");
        for (Reservation reservation : reservations.values()) {
            System.out.println("  - " + reservation);
        }
        System.out.println("============================================================");
    }

    private Reservation getRequiredReservation(String reservationId) {
        Reservation reservation = reservations.get(reservationId);
        if (reservation == null) {
            throw new ReservationException("Reservation not found: " + reservationId);
        }
        return reservation;
    }

    private boolean hasConflictingReservation(int tableNumber, LocalDateTime start, int durationMinutes) {
        for (Reservation existing : reservations.values()) {
            if (existing.isActive()
                    && existing.getTable().getTableNumber() == tableNumber
                    && existing.overlapsWith(start, durationMinutes)) {
                return true;
            }
        }
        return false;
    }

    private boolean hasOtherConfirmedReservation(int tableNumber, String excludedReservationId) {
        for (Reservation existing : reservations.values()) {
            if (!existing.getReservationId().equals(excludedReservationId)
                    && existing.getStatus() == ReservationStatus.CONFIRMED
                    && existing.getTable().getTableNumber() == tableNumber) {
                return true;
            }
        }
        return false;
    }

    /**
     * Dispatches notifications polymorphically to all registered {@link ReservationNotifier} channels.
     */
    private void notifyCustomer(Customer customer, String message) {
        for (ReservationNotifier notifier : notifiers) {
            notifier.sendNotification(customer, message);
        }
    }
}
