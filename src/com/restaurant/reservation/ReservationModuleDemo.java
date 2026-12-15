package com.restaurant.reservation;

import com.restaurant.reservation.exception.ReservationException;
import com.restaurant.reservation.model.Customer;
import com.restaurant.reservation.model.OutdoorTable;
import com.restaurant.reservation.model.RegularCustomer;
import com.restaurant.reservation.model.Reservable;
import com.restaurant.reservation.model.Reservation;
import com.restaurant.reservation.model.ReservationStatus;
import com.restaurant.reservation.model.Restaurant;
import com.restaurant.reservation.model.StandardTable;
import com.restaurant.reservation.model.Table;
import com.restaurant.reservation.model.TableStatus;
import com.restaurant.reservation.model.VipCustomer;
import com.restaurant.reservation.model.VipTable;
import com.restaurant.reservation.service.EmailNotifier;
import com.restaurant.reservation.service.ReservationManager;
import com.restaurant.reservation.service.SmsNotifier;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 * Console demo and verification runner for the Restaurant &amp; Reservation Management module.
 *
 * <p>Exercises all four OOP pillars (Encapsulation, Abstraction, Inheritance, Polymorphism)
 * across happy paths, lifecycle transitions, and business-rule validations.</p>
 */
public class ReservationModuleDemo {

    private static int checksPassed = 0;

    public static void main(String[] args) {
        System.out.println("=== Restaurant & Reservation Management Module Demo ===\n");

        // 1. Setup Restaurant & Polymorphic Tables
        System.out.println("--- 1. Setting up Restaurant & Tables ---");
        Restaurant restaurant = new Restaurant(
                "Bosphorus Bistro",
                "120 Harbor Ave, Istanbul",
                LocalTime.of(10, 0),
                LocalTime.of(23, 0)
        );
        ReservationManager manager = new ReservationManager(restaurant);
        manager.addNotifier(new EmailNotifier());
        manager.addNotifier(new SmsNotifier());

        manager.addTable(new StandardTable(1, 4, "Main Hall - Window", true));
        manager.addTable(new OutdoorTable(2, 6, "Garden Terrace", true, true));
        manager.addTable(new VipTable(3, 8, "Skyline Private Suite", 300.0, true));

        // Polymorphic check through Reservable interface
        for (Reservable reservable : restaurant.getTables()) {
            System.out.printf("  Registered %s Table #%d | Capacity: %d | Base Fee (4 guests): $%.2f%n",
                    reservable.getTableType(),
                    reservable.getTableNumber(),
                    reservable.getCapacity(),
                    reservable.calculateReservationFee(4));
        }
        assertCheck(restaurant.getTables().size() == 3, "Three tables registered");

        // 2. Register Polymorphic Customers
        System.out.println("\n--- 2. Registering Customers ---");
        RegularCustomer regular = new RegularCustomer("CUST-01", "Alice Demir", "+90-555-0101", "alice@example.com", 4);
        VipCustomer goldVip = new VipCustomer("CUST-02", "Mehmet Kaya", "+90-555-0202", "mehmet@example.com",
                "GOLD", "Prefers quiet corner");
        VipCustomer platinumVip = new VipCustomer("CUST-03", "Selin Yilmaz", "+90-555-0303", "selin@example.com",
                "PLATINUM", "Allergic to peanuts");

        manager.registerCustomer(regular);
        manager.registerCustomer(goldVip);
        manager.registerCustomer(platinumVip);

        for (Customer customer : manager.getAllCustomers()) {
            System.out.println("  " + customer.getSummary());
        }
        assertCheck(manager.getAllCustomers().size() == 3, "Three customers registered");

        // 3. Search Available Tables
        System.out.println("\n--- 3. Searching Available Tables ---");
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        LocalDateTime dinnerSlot = LocalDateTime.of(tomorrow, LocalTime.of(19, 0));
        List<Table> availableForFive = manager.findAvailableTables(dinnerSlot, 120, 5);
        System.out.println("  Available tables for 5 guests at 19:00: " + availableForFive.size());
        for (Table table : availableForFive) {
            System.out.println("    * " + table);
        }
        assertCheck(availableForFive.size() == 2, "Tables #2 (cap 6) and #3 (cap 8) fit 5 guests");

        // 4. Create Reservations & Verify Polymorphic Fees + Notifications
        System.out.println("\n--- 4. Creating Reservations (Polymorphic Fee & Discount) ---");
        Reservation resStandard = manager.createReservation(
                regular.getCustomerId(), 1, dinnerSlot, 90, 2, "Window seat please"
        );
        assertCheck(resStandard.getReservationFee() == 0.0, "Standard table fee is $0.00");

        Reservation resOutdoor = manager.createReservation(
                goldVip.getCustomerId(), 2, dinnerSlot, 120, 4, "Near heater"
        );
        // Outdoor base fee for 4 guests = 4 * $5 = $20.00; GOLD 15% discount => $17.00
        assertCheck(resOutdoor.getReservationFee() == 17.0, "Outdoor table with GOLD 15% discount is $17.00");

        Reservation resVip = manager.createReservation(
                platinumVip.getCustomerId(), 3, dinnerSlot, 150, 6, "Anniversary dinner"
        );
        // VIP base fee for 6 guests = $50 + 6 * $15 = $140.00; PLATINUM 25% discount => $105.00
        assertCheck(resVip.getReservationFee() == 105.0, "VIP table with PLATINUM 25% discount is $105.00");

        // 5. Reservation Lifecycle: PENDING -> CONFIRMED -> SEATED -> COMPLETED
        System.out.println("\n--- 5. Testing Full Reservation Lifecycle ---");
        manager.confirmReservation(resStandard.getReservationId());
        assertCheck(resStandard.getStatus() == ReservationStatus.CONFIRMED, "Reservation confirmed");
        assertCheck(resStandard.getTable().getStatus() == TableStatus.RESERVED, "Table #1 marked RESERVED");

        manager.checkInReservation(resStandard.getReservationId());
        assertCheck(resStandard.getStatus() == ReservationStatus.SEATED, "Reservation seated");
        assertCheck(resStandard.getTable().getStatus() == TableStatus.OCCUPIED, "Table #1 marked OCCUPIED");

        manager.completeReservation(resStandard.getReservationId());
        assertCheck(resStandard.getStatus() == ReservationStatus.COMPLETED, "Reservation completed");
        assertCheck(resStandard.getTable().getStatus() == TableStatus.AVAILABLE, "Table #1 released to AVAILABLE");
        assertCheck(regular.getVisitCount() == 5, "RegularCustomer visit count incremented to 5");
        assertCheck(regular.getDiscountRate() == 0.05, "RegularCustomer unlocked 5% loyalty discount");

        // 6. Cancellation & Re-booking the Freed Slot
        System.out.println("\n--- 6. Testing Cancellation & Slot Reuse ---");
        manager.confirmReservation(resOutdoor.getReservationId());
        manager.cancelReservation(resOutdoor.getReservationId());
        assertCheck(resOutdoor.getStatus() == ReservationStatus.CANCELLED, "Outdoor reservation cancelled");
        assertCheck(resOutdoor.getTable().getStatus() == TableStatus.AVAILABLE, "Table #2 returned to AVAILABLE");

        Reservation rebookedOutdoor = manager.createReservation(
                regular.getCustomerId(), 2, dinnerSlot, 120, 4, "Re-booked after cancellation"
        );
        // Outdoor base fee for 4 guests = $20.00; RegularCustomer now has 5% loyalty discount => $19.00
        assertCheck(rebookedOutdoor.getReservationFee() == 19.0, "Loyalty 5% discount applied ($19.00)");

        // 7. Encapsulation & Business Rule Error Scenarios
        System.out.println("\n--- 7. Verifying Business Rules & Encapsulation Guards ---");
        expectReservationException("Regular customer booking VIP table", () ->
                manager.createReservation(regular.getCustomerId(), 3,
                        LocalDateTime.of(tomorrow, LocalTime.of(14, 0)), 90, 4, "")
        );

        expectReservationException("Overlapping reservation on Table #3", () ->
                manager.createReservation(goldVip.getCustomerId(), 3,
                        LocalDateTime.of(tomorrow, LocalTime.of(20, 0)), 90, 4, "")
        );

        expectReservationException("Guest count exceeding table capacity", () ->
                manager.createReservation(goldVip.getCustomerId(), 1,
                        LocalDateTime.of(tomorrow, LocalTime.of(13, 0)), 60, 6, "")
        );

        expectReservationException("Reservation outside operating hours", () ->
                manager.createReservation(goldVip.getCustomerId(), 1,
                        LocalDateTime.of(tomorrow, LocalTime.of(22, 30)), 90, 2, "")
        );

        expectReservationException("Cancelling an already COMPLETED reservation", () ->
                manager.cancelReservation(resStandard.getReservationId())
        );

        // Final Summary
        System.out.println();
        manager.printRestaurantSummary();
        System.out.println("\nALL VERIFICATION CHECKS PASSED (" + checksPassed + " assertions).");
    }

    private static void assertCheck(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError("FAILED: " + description);
        }
        checksPassed++;
        System.out.println("  [PASS] " + description);
    }

    private static void expectReservationException(String scenario, Runnable action) {
        try {
            action.run();
            throw new AssertionError("FAILED: Expected ReservationException for -> " + scenario);
        } catch (ReservationException ex) {
            checksPassed++;
            System.out.println("  [PASS] " + scenario + " -> Rejected as expected: \"" + ex.getMessage() + "\"");
        }
    }
}
