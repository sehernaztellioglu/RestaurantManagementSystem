package com.restaurant.reservation.service;

import com.restaurant.reservation.model.Customer;

/**
 * Console-simulated SMS notification channel.
 *
 * <p><b>OOP Pillar — Polymorphism:</b> Implements {@link ReservationNotifier}
 * to deliver updates to a customer's phone number.</p>
 */
public class SmsNotifier implements ReservationNotifier {

    @Override
    public void sendNotification(Customer customer, String message) {
        if (customer == null || message == null) {
            return;
        }
        System.out.printf("  [SMS   -> %s] %s%n", customer.getPhoneNumber(), message);
    }
}
