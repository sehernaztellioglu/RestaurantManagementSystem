package com.restaurant.reservation.service;

import com.restaurant.reservation.model.Customer;

/**
 * Console-simulated email notification channel.
 *
 * <p><b>OOP Pillar — Polymorphism:</b> Implements {@link ReservationNotifier}
 * to deliver updates to a customer's email address.</p>
 */
public class EmailNotifier implements ReservationNotifier {

    @Override
    public void sendNotification(Customer customer, String message) {
        if (customer == null || message == null) {
            return;
        }
        System.out.printf("  [EMAIL -> %s] %s%n", customer.getEmail(), message);
    }
}
