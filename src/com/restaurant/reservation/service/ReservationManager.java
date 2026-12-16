package com.restaurant.reservation.service;

import com.restaurant.reservation.exception.InvalidCapacityException;
import com.restaurant.reservation.exception.ReservationException;
import com.restaurant.reservation.exception.TableNotAvailableException;
import com.restaurant.reservation.model.BaseEntity;
import com.restaurant.reservation.model.Customer;
import com.restaurant.reservation.model.Reservable;
import com.restaurant.reservation.model.Reservation;
import com.restaurant.reservation.model.Restaurant;
import com.restaurant.reservation.model.Table;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Restorandaki masa ve rezervasyon işlemlerini yöneten ana servis sınıfıdır.
 * OOP: Encapsulation (rezervasyon listesini korur), Polymorphism (BaseEntity ve Reservable
 * üzerinden çalışır) ve Method Overloading (findAvailableTables ve createReservation metotları).
 */
public class ReservationManager {

    private final Restaurant restaurant;
    private final List<Reservation> reservations;
    private int nextReservationNumber;
    private int nextCustomerNumber;

    public ReservationManager(Restaurant restaurant) {
        if (restaurant == null) {
            throw new IllegalArgumentException("Restaurant cannot be null.");
        }
        this.restaurant = restaurant;
        this.reservations = new ArrayList<>();
        this.nextReservationNumber = 1001;
        this.nextCustomerNumber = 1;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void addTable(Table table) {
        restaurant.addTable(table);
    }

    public List<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }

    /**
     * Şu an müsait olan tüm masaları listeler.
     * OOP: Method Overloading (kapasite parametreli findAvailableTables metoduyla aşırı yüklenmiştir).
     */
    public List<Table> findAvailableTables() {
        List<Table> available = new ArrayList<>();
        for (Table table : restaurant.getTables()) {
            if (table.isAvailable()) {
                available.add(table);
            }
        }
        return available;
    }

    /**
     * En az belirtilen kişi sayısını alabilecek müsait masaları listeler.
     * OOP: Method Overloading (parametresiz findAvailableTables metoduyla aşırı yüklenmiştir).
     */
    public List<Table> findAvailableTables(int minCapacity) {
        if (minCapacity <= 0) {
            throw new InvalidCapacityException("Minimum capacity must be greater than zero.");
        }
        List<Table> available = new ArrayList<>();
        for (Table table : restaurant.getTables()) {
            if (table.isAvailable() && table.getCapacity() >= minCapacity) {
                available.add(table);
            }
        }
        return available;
    }

    /**
     * Hazır bir Customer nesnesi kullanarak yeni rezervasyon oluşturur.
     * OOP: Method Overloading (doğrudan isim ve telefon alan createReservation metoduyla aşırı yüklenmiştir).
     */
    public Reservation createReservation(Customer customer, int tableNumber,
                                         LocalDateTime dateTime, int guestCount) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }

        Table table = restaurant.findTable(tableNumber);
        if (table == null) {
            throw new TableNotAvailableException("Table #" + tableNumber + " does not exist.");
        }
        if (!table.isAvailable()) {
            throw new TableNotAvailableException("Table #" + tableNumber + " is not available.");
        }
        if (guestCount <= 0 || guestCount > table.getCapacity()) {
            throw new InvalidCapacityException(
                    "Guest count (" + guestCount + ") exceeds Table #" + tableNumber
                            + " capacity (" + table.getCapacity() + ")."
            );
        }

        String reservationId = "RES-" + (nextReservationNumber++);
        Reservation reservation = new Reservation(reservationId, customer, table, dateTime, guestCount);

        // Polimorfizm: Masayı Reservable arayüz referansı üzerinden rezerve ediyoruz
        Reservable reservableTable = table;
        reservableTable.reserve();

        reservations.add(reservation);
        return reservation;
    }

    /**
     * Müşteri adı ve telefon numarasıyla doğrudan yeni rezervasyon oluşturur.
     * OOP: Method Overloading (Customer nesnesi alan createReservation metoduyla aşırı yüklenmiştir).
     */
    public Reservation createReservation(String customerName, String phoneNumber,
                                         int tableNumber, LocalDateTime dateTime, int guestCount) {
        String customerId = "CUST-" + (nextCustomerNumber++);
        Customer customer = new Customer(customerId, customerName, phoneNumber);
        return createReservation(customer, tableNumber, dateTime, guestCount);
    }

    /**
     * Aktif rezervasyonu tamamlar ve masayı tekrar müsait hale getirir.
     */
    public void completeReservation(String reservationId) {
        Reservation reservation = getRequiredReservation(reservationId);
        reservation.complete();
        reservation.getTable().release();
    }

    /**
     * Aktif rezervasyonu iptal eder ve masayı tekrar müsait hale getirir.
     */
    public void cancelReservation(String reservationId) {
        Reservation reservation = getRequiredReservation(reservationId);
        reservation.cancel();
        reservation.getTable().release();
    }

    /**
     * Verilen müşteri adına ait tüm rezervasyonları döndürür (büyük/küçük harf duyarsız).
     */
    public List<Reservation> getReservationsByCustomerName(String customerName) {
        List<Reservation> result = new ArrayList<>();
        if (customerName == null) {
            return result;
        }
        for (Reservation reservation : reservations) {
            if (reservation.getCustomer().getFullName().equalsIgnoreCase(customerName.trim())) {
                result.add(reservation);
            }
        }
        return result;
    }

    /**
     * Herhangi bir BaseEntity nesnesinin özetini ekrana yazdırır.
     * OOP: Polymorphism (Restaurant, Table, Customer ve Reservation nesneleri tek metotla yazdırılır).
     */
    public void printEntitySummary(BaseEntity entity) {
        if (entity != null) {
            System.out.println("  " + entity.getSummary());
        }
    }

    /**
     * Restoranın, masaların ve tüm rezervasyonların genel özetini konsola yazdırır.
     */
    public void printSummary() {
        System.out.println("==========================================");
        printEntitySummary(restaurant);
        System.out.println("Tables:");
        for (Table table : restaurant.getTables()) {
            printEntitySummary(table);
        }
        System.out.println("Reservations:");
        for (Reservation reservation : reservations) {
            printEntitySummary(reservation);
        }
        System.out.println("==========================================");
    }

    private Reservation getRequiredReservation(String reservationId) {
        for (Reservation reservation : reservations) {
            if (reservation.getId().equals(reservationId)) {
                return reservation;
            }
        }
        throw new ReservationException("Reservation not found: " + reservationId);
    }
}
