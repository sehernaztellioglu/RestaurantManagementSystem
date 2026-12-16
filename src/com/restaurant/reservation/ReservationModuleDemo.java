package com.restaurant.reservation;

import com.restaurant.reservation.exception.InvalidCapacityException;
import com.restaurant.reservation.exception.ReservationException;
import com.restaurant.reservation.exception.TableNotAvailableException;
import com.restaurant.reservation.model.BaseEntity;
import com.restaurant.reservation.model.Customer;
import com.restaurant.reservation.model.Reservation;
import com.restaurant.reservation.model.Restaurant;
import com.restaurant.reservation.model.Table;
import com.restaurant.reservation.service.ReservationManager;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Restoran ve Rezervasyon modülünü konsolda test eden örnek (demo) sınıfıdır.
 * Encapsulation, Abstraction, Inheritance, Polymorphism, Overriding, Overloading
 * ve Exception Handling özelliklerini adım adım gösterir.
 */
public class ReservationModuleDemo {

    public static void main(String[] args) {
        System.out.println("=== Restaurant & Reservation Module Demo ===\n");

        // 1. Restoran ve yönetici nesnesini oluştur
        Restaurant restaurant = new Restaurant("REST-1", "Bosphorus Bistro", "Istanbul");
        ReservationManager manager = new ReservationManager(restaurant);

        // 2. Restorana masaları ekle
        Table table1 = new Table("TBL-1", 1, 2);
        Table table2 = new Table("TBL-2", 2, 4);
        Table table3 = new Table("TBL-3", 3, 6);
        manager.addTable(table1);
        manager.addTable(table2);
        manager.addTable(table3);

        // 3. Method Overloading örneği: findTable(int) ve findTable(String)
        System.out.println("--- Method Overloading: Restaurant.findTable ---");
        System.out.println("  By number (2): " + restaurant.findTable(2));
        System.out.println("  By ID (TBL-3): " + restaurant.findTable("TBL-3"));

        // 4. Method Overloading örneği: findAvailableTables() ve findAvailableTables(int)
        System.out.println("\n--- Method Overloading: findAvailableTables ---");
        List<Table> allAvailable = manager.findAvailableTables();
        List<Table> forFourGuests = manager.findAvailableTables(4);
        System.out.println("  All available tables: " + allAvailable.size());
        System.out.println("  Available tables for 4+ guests: " + forFourGuests.size());

        // 5. Method Overloading örneği: createReservation(Customer, ...) ve createReservation(ad, telefon, ...)
        System.out.println("\n--- Method Overloading: createReservation ---");
        LocalDateTime dinnerTime = LocalDateTime.of(2026, 12, 20, 19, 30);

        Customer alice = new Customer("CUST-0", "Alice Demir", "0555-111-2233");
        Reservation res1 = manager.createReservation(alice, 2, dinnerTime, 3);
        Reservation res2 = manager.createReservation("Mehmet Kaya", "0555-444-5566", 3, dinnerTime, 5);
        System.out.println("  Created: " + res1);
        System.out.println("  Created: " + res2);

        // 6. Polimorfizm örneği: Farklı nesneler BaseEntity dizisinde tutulup kendi getSummary() metodunu çalıştırır
        System.out.println("\n--- Polymorphism via BaseEntity ---");
        BaseEntity[] entities = {restaurant, table1, alice, res1};
        for (BaseEntity entity : entities) {
            manager.printEntitySummary(entity);
        }

        // 7. Rezervasyon tamamlama ve iptal etme
        System.out.println("\n--- Complete & Cancel Reservations ---");
        manager.completeReservation(res1.getId());
        System.out.println("  Completed: " + res1 + " | Table #2 available? " + table2.isAvailable());

        manager.cancelReservation(res2.getId());
        System.out.println("  Cancelled: " + res2 + " | Table #3 available? " + table3.isAvailable());

        // 8. Exception Handling örneği: Her özel hata türü ayrı try-catch ile yakalanır
        System.out.println("\n--- Exception Handling (try-catch) ---");

        // 8a. TableNotAvailableException: Zaten rezerve edilmiş masayı tekrar rezerve etme denemesi
        manager.createReservation("Selin Yilmaz", "0555-777-8899", 1, dinnerTime, 2);
        try {
            manager.createReservation("Can Ozkan", "0555-000-1122", 1, dinnerTime, 2);
        } catch (TableNotAvailableException ex) {
            System.out.println("  [Caught TableNotAvailableException] " + ex.getMessage());
        }

        // 8b. InvalidCapacityException: Masa kapasitesinden fazla kişi girme denemesi
        try {
            manager.createReservation("Can Ozkan", "0555-000-1122", 2, dinnerTime, 10);
        } catch (InvalidCapacityException ex) {
            System.out.println("  [Caught InvalidCapacityException] " + ex.getMessage());
        }

        // 8c. ReservationException: Tamamlanmış bir rezervasyonu iptal etmeye çalışma
        try {
            manager.cancelReservation(res1.getId());
        } catch (ReservationException ex) {
            System.out.println("  [Caught ReservationException] " + ex.getMessage());
        }

        // 9. Genel özeti yazdır
        System.out.println();
        manager.printSummary();
    }
}
