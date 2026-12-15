package com.restaurant.reservation.service;

import com.restaurant.reservation.model.Customer;

/**
 * Defines a notification channel for delivering reservation updates to customers.
 *
 * <p><b>OOP Pillar — Abstraction:</b> Decouples {@link ReservationManager} from
 * concrete notification mechanisms (e.g., email, SMS) so new channels can be added
 * without modifying reservation management logic.</p>
 */
public interface ReservationNotifier {

    /**
     * Sends a notification message to the given customer.
     *
     * <p><b>OOP Pillar — Polymorphism:</b> Each implementation delivers the message
     * through its own channel.</p>
     *
     * @param customer recipient customer
     * @param message  notification text
     */
    void sendNotification(Customer customer, String message);
}
