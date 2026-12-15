package com.restaurant.reservation.model;

/**
 * Represents a VIP restaurant member with tier-based discounts and VIP table access.
 *
 * <p><b>OOP Pillars — Inheritance &amp; Polymorphism:</b> Extends {@link Customer} with
 * {@code membershipTier} ("GOLD" or "PLATINUM") and {@code specialNotes}, overriding
 * {@link #getDiscountRate()} and {@link #hasVipAccess()} to provide VIP privileges.</p>
 */
public class VipCustomer extends Customer {

    private static final double GOLD_DISCOUNT = 0.15;
    private static final double PLATINUM_DISCOUNT = 0.25;

    private String membershipTier;
    private String specialNotes;

    /**
     * Constructs a new {@code VipCustomer}.
     *
     * @param customerId     unique customer ID
     * @param fullName       customer full name
     * @param phoneNumber    customer phone number
     * @param email          customer email address
     * @param membershipTier VIP tier ("GOLD" or "PLATINUM")
     * @param specialNotes   optional hospitality notes or preferences
     */
    public VipCustomer(String customerId, String fullName, String phoneNumber, String email,
                       String membershipTier, String specialNotes) {
        super(customerId, fullName, phoneNumber, email);
        setMembershipTier(membershipTier);
        this.specialNotes = specialNotes == null ? "" : specialNotes.trim();
    }

    public String getMembershipTier() {
        return membershipTier;
    }

    /**
     * Sets the VIP membership tier ("GOLD" or "PLATINUM").
     *
     * <p><b>OOP Pillar — Encapsulation:</b> Validates tier values against supported tiers.</p>
     *
     * @param membershipTier "GOLD" or "PLATINUM" (case-insensitive)
     */
    public void setMembershipTier(String membershipTier) {
        if (membershipTier == null) {
            throw new IllegalArgumentException("Membership tier cannot be null.");
        }
        String normalized = membershipTier.trim().toUpperCase();
        if (!normalized.equals("GOLD") && !normalized.equals("PLATINUM")) {
            throw new IllegalArgumentException("Unsupported VIP tier: " + membershipTier + " (expected GOLD or PLATINUM).");
        }
        this.membershipTier = normalized;
    }

    public String getSpecialNotes() {
        return specialNotes;
    }

    public void setSpecialNotes(String specialNotes) {
        this.specialNotes = specialNotes == null ? "" : specialNotes.trim();
    }

    @Override
    public String getCustomerType() {
        return "VIP - " + membershipTier;
    }

    /**
     * Returns 25% discount for PLATINUM members and 15% discount for GOLD members.
     *
     * <p><b>OOP Pillar — Polymorphism:</b> Overrides {@link Customer#getDiscountRate()}.</p>
     */
    @Override
    public double getDiscountRate() {
        return "PLATINUM".equals(membershipTier) ? PLATINUM_DISCOUNT : GOLD_DISCOUNT;
    }

    @Override
    public boolean hasVipAccess() {
        return true;
    }
}
