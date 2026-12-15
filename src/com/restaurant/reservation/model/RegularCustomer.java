package com.restaurant.reservation.model;

/**
 * Represents a standard (non-VIP) restaurant customer with visit-based loyalty tracking.
 *
 * <p><b>OOP Pillars — Inheritance &amp; Polymorphism:</b> Extends {@link Customer}, tracks
 * completed {@code visitCount}, and overrides {@link #getDiscountRate()} to grant a 5%
 * loyalty discount once the customer reaches 5 completed visits.</p>
 */
public class RegularCustomer extends Customer {

    private static final int LOYALTY_THRESHOLD = 5;
    private static final double LOYALTY_DISCOUNT_RATE = 0.05;

    private int visitCount;

    /**
     * Constructs a new {@code RegularCustomer} starting with zero completed visits.
     *
     * @param customerId  unique customer ID
     * @param fullName    customer full name
     * @param phoneNumber customer phone number
     * @param email       customer email address
     */
    public RegularCustomer(String customerId, String fullName, String phoneNumber, String email) {
        this(customerId, fullName, phoneNumber, email, 0);
    }

    /**
     * Constructs a {@code RegularCustomer} with an initial visit count.
     *
     * @param customerId  unique customer ID
     * @param fullName    customer full name
     * @param phoneNumber customer phone number
     * @param email       customer email address
     * @param visitCount  non-negative initial visit count
     */
    public RegularCustomer(String customerId, String fullName, String phoneNumber, String email, int visitCount) {
        super(customerId, fullName, phoneNumber, email);
        if (visitCount < 0) {
            throw new IllegalArgumentException("Visit count cannot be negative.");
        }
        this.visitCount = visitCount;
    }

    public int getVisitCount() {
        return visitCount;
    }

    /**
     * Increments the customer's completed visit count by one.
     *
     * <p><b>OOP Pillar — Encapsulation:</b> Controlled mutation of {@code visitCount}.</p>
     */
    public void incrementVisitCount() {
        this.visitCount++;
    }

    @Override
    public String getCustomerType() {
        return "Regular (Visits: " + visitCount + ")";
    }

    /**
     * Grants a 5% loyalty discount after 5 or more completed visits; 0% otherwise.
     *
     * <p><b>OOP Pillar — Polymorphism:</b> Overrides {@link Customer#getDiscountRate()}.</p>
     */
    @Override
    public double getDiscountRate() {
        return visitCount >= LOYALTY_THRESHOLD ? LOYALTY_DISCOUNT_RATE : 0.0;
    }

    @Override
    public boolean hasVipAccess() {
        return false;
    }
}
