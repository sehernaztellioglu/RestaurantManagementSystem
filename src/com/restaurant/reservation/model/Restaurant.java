package com.restaurant.reservation.model;

import com.restaurant.reservation.exception.ReservationException;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Represents a restaurant with its operating hours and managed collection of {@link Table} instances.
 *
 * <p><b>OOP Pillars — Encapsulation &amp; Polymorphism:</b> Protects restaurant metadata and
 * internal table list (returning an unmodifiable view) while storing concrete {@link StandardTable},
 * {@link OutdoorTable}, and {@link VipTable} objects polymorphically under the {@link Table} base type.</p>
 */
public class Restaurant {

    private String name;
    private String address;
    private LocalTime openingTime;
    private LocalTime closingTime;
    private final List<Table> tables;

    /**
     * Constructs a new {@code Restaurant} with validated details and operating hours.
     *
     * @param name        non-blank restaurant name
     * @param address     non-blank restaurant address
     * @param openingTime daily opening time (must be before {@code closingTime})
     * @param closingTime daily closing time
     */
    public Restaurant(String name, String address, LocalTime openingTime, LocalTime closingTime) {
        setName(name);
        setAddress(address);
        setOperatingHours(openingTime, closingTime);
        this.tables = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    /**
     * Updates the restaurant name.
     *
     * <p><b>OOP Pillar — Encapsulation:</b> Rejects null or blank values.</p>
     *
     * @param name non-blank restaurant name
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Restaurant name cannot be null or blank.");
        }
        this.name = name.trim();
    }

    public String getAddress() {
        return address;
    }

    /**
     * Updates the restaurant address.
     *
     * <p><b>OOP Pillar — Encapsulation:</b> Rejects null or blank values.</p>
     *
     * @param address non-blank restaurant address
     */
    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Restaurant address cannot be null or blank.");
        }
        this.address = address.trim();
    }

    public LocalTime getOpeningTime() {
        return openingTime;
    }

    public LocalTime getClosingTime() {
        return closingTime;
    }

    /**
     * Updates the daily opening and closing hours.
     *
     * <p><b>OOP Pillar — Encapsulation:</b> Ensures {@code openingTime} is strictly before {@code closingTime}.</p>
     *
     * @param openingTime non-null opening time
     * @param closingTime non-null closing time
     */
    public void setOperatingHours(LocalTime openingTime, LocalTime closingTime) {
        if (openingTime == null || closingTime == null) {
            throw new IllegalArgumentException("Opening and closing times cannot be null.");
        }
        if (!openingTime.isBefore(closingTime)) {
            throw new IllegalArgumentException("Opening time must be before closing time.");
        }
        this.openingTime = openingTime;
        this.closingTime = closingTime;
    }

    /**
     * Registers a new {@link Table} in the restaurant, preventing duplicate table numbers.
     *
     * <p><b>OOP Pillar — Polymorphism:</b> Accepts any subclass of {@link Table}.</p>
     *
     * @param table non-null table to add
     */
    public void addTable(Table table) {
        if (table == null) {
            throw new IllegalArgumentException("Table cannot be null.");
        }
        if (findTableByNumber(table.getTableNumber()).isPresent()) {
            throw new ReservationException("Table #" + table.getTableNumber() + " already exists in " + name + ".");
        }
        tables.add(table);
    }

    /**
     * Looks up a table by its unique table number.
     *
     * @param tableNumber table number to search for
     * @return {@link Optional} containing the matching table, or empty if not found
     */
    public Optional<Table> findTableByNumber(int tableNumber) {
        for (Table table : tables) {
            if (table.getTableNumber() == tableNumber) {
                return Optional.of(table);
            }
        }
        return Optional.empty();
    }

    /**
     * Returns an unmodifiable view of all tables in this restaurant.
     *
     * <p><b>OOP Pillar — Encapsulation:</b> Prevents external callers from mutating internal state.</p>
     *
     * @return unmodifiable list of tables
     */
    public List<Table> getTables() {
        return Collections.unmodifiableList(tables);
    }

    /**
     * Checks whether a reservation starting at {@code start} with {@code durationMinutes}
     * fits completely within the restaurant's same-day operating hours.
     *
     * @param start           reservation start date-time
     * @param durationMinutes reservation duration in minutes
     * @return {@code true} if the entire reservation falls within operating hours
     */
    public boolean isWithinOperatingHours(LocalDateTime start, int durationMinutes) {
        if (start == null || durationMinutes <= 0) {
            return false;
        }
        LocalDateTime end = start.plusMinutes(durationMinutes);
        if (!start.toLocalDate().equals(end.toLocalDate())) {
            return false;
        }
        LocalTime startTime = start.toLocalTime();
        LocalTime endTime = end.toLocalTime();
        return !startTime.isBefore(openingTime) && !endTime.isAfter(closingTime);
    }

    /**
     * Computes the total seating capacity across all operational tables.
     *
     * @return sum of capacities of operational tables
     */
    public int getTotalOperationalCapacity() {
        int total = 0;
        for (Table table : tables) {
            if (table.isOperational()) {
                total += table.getCapacity();
            }
        }
        return total;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) | Hours: %s - %s | Tables: %d | Operational Capacity: %d",
                name, address, openingTime, closingTime, tables.size(), getTotalOperationalCapacity());
    }
}
