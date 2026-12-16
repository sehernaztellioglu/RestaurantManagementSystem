package com.restaurant.reservation.model;

import com.restaurant.reservation.exception.InvalidCapacityException;
import com.restaurant.reservation.exception.ReservationException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Bir müşteri ile bir masayı belirli tarih, saat ve kişi sayısıyla eşleştiren rezervasyon sınıfıdır.
 * OOP: Inheritance (BaseEntity'den kalıtım) ve Encapsulation (kapasite kontrolü ile
 * ACTIVE -> COMPLETED veya ACTIVE -> CANCELLED durum geçişlerini korur).
 */
public class Reservation extends BaseEntity {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final Customer customer;
    private final Table table;
    private final LocalDateTime dateTime;
    private final int guestCount;
    private ReservationStatus status;

    public Reservation(String id, Customer customer, Table table, LocalDateTime dateTime, int guestCount) {
        super(id);
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }
        if (table == null) {
            throw new IllegalArgumentException("Table cannot be null.");
        }
        if (dateTime == null) {
            throw new IllegalArgumentException("Reservation date/time cannot be null.");
        }
        if (guestCount <= 0 || guestCount > table.getCapacity()) {
            throw new InvalidCapacityException(
                    "Guest count (" + guestCount + ") is invalid for Table #" + table.getTableNumber()
                            + " (capacity: " + table.getCapacity() + ")."
            );
        }

        this.customer = customer;
        this.table = table;
        this.dateTime = dateTime;
        this.guestCount = guestCount;
        this.status = ReservationStatus.ACTIVE;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Table getTable() {
        return table;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public int getGuestCount() {
        return guestCount;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    /**
     * Aktif rezervasyonu COMPLETED (tamamlandı) durumuna geçirir.
     * OOP: Encapsulation (aktif olmayan rezervasyonun tamamlanmasını engeller).
     */
    public void complete() {
        if (status != ReservationStatus.ACTIVE) {
            throw new ReservationException("Only ACTIVE reservations can be completed (current: " + status + ").");
        }
        this.status = ReservationStatus.COMPLETED;
    }

    /**
     * Aktif rezervasyonu CANCELLED (iptal edildi) durumuna geçirir.
     * OOP: Encapsulation (tamamlanmış veya zaten iptal edilmiş rezervasyonun tekrar iptalini engeller).
     */
    public void cancel() {
        if (status != ReservationStatus.ACTIVE) {
            throw new ReservationException("Only ACTIVE reservations can be cancelled (current: " + status + ").");
        }
        this.status = ReservationStatus.CANCELLED;
    }

    @Override
    public String getSummary() {
        return String.format("Reservation %s | %s | Table #%d | %s | Guests: %d | Status: %s",
                getId(), customer.getFullName(), table.getTableNumber(),
                dateTime.format(FORMATTER), guestCount, status);
    }
}
