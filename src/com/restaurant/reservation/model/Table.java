package com.restaurant.reservation.model;

import com.restaurant.reservation.exception.InvalidCapacityException;
import com.restaurant.reservation.exception.TableNotAvailableException;

/**
 * Restorandaki rezerve edilebilir bir masayı temsil eder.
 * OOP: Inheritance (BaseEntity'den kalıtım), Abstraction (Reservable arayüzü),
 * Encapsulation (doğrulamalı alanlar ve kontrollü durum geçişleri).
 */
public class Table extends BaseEntity implements Reservable {

    private final int tableNumber;
    private int capacity;
    private TableStatus status;

    public Table(String id, int tableNumber, int capacity) {
        super(id);
        if (tableNumber <= 0) {
            throw new IllegalArgumentException("Table number must be positive.");
        }
        this.tableNumber = tableNumber;
        setCapacity(capacity);
        this.status = TableStatus.AVAILABLE;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    /**
     * Masanın oturma kapasitesini günceller.
     * OOP: Encapsulation (0 veya negatif kapasite girilmesini engeller).
     */
    public void setCapacity(int capacity) {
        if (capacity <= 0) {
            throw new InvalidCapacityException("Table capacity must be greater than zero.");
        }
        this.capacity = capacity;
    }

    public TableStatus getStatus() {
        return status;
    }

    @Override
    public boolean isAvailable() {
        return status == TableStatus.AVAILABLE;
    }

    /**
     * Masa müsaitse durumunu RESERVED yapar; müsait değilse hata fırlatır.
     * OOP: Overriding (Reservable.reserve metodunu uygular) ve Encapsulation (çift rezervasyonu engeller).
     */
    @Override
    public void reserve() {
        if (!isAvailable()) {
            throw new TableNotAvailableException("Table #" + tableNumber + " is not available (status: " + status + ").");
        }
        this.status = TableStatus.RESERVED;
    }

    /**
     * Misafirler masaya oturduğunda durumu OCCUPIED yapar.
     */
    public void occupy() {
        if (status == TableStatus.OCCUPIED) {
            throw new TableNotAvailableException("Table #" + tableNumber + " is already occupied.");
        }
        this.status = TableStatus.OCCUPIED;
    }

    /**
     * Masayı tekrar AVAILABLE (müsait) durumuna döndürür.
     * OOP: Overriding (Reservable.release metodunu uygular).
     */
    @Override
    public void release() {
        this.status = TableStatus.AVAILABLE;
    }

    @Override
    public String getSummary() {
        return String.format("Table #%d (ID: %s | Capacity: %d | Status: %s)",
                tableNumber, getId(), capacity, status);
    }
}
