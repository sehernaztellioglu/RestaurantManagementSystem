package com.restaurant.reservation.model;

/**
 * Abstract base class representing a restaurant customer.
 *
 * <p><b>OOP Pillars — Abstraction &amp; Encapsulation:</b> Encapsulates validated customer
 * identity and contact fields ({@code customerId}, {@code fullName}, {@code phoneNumber},
 * {@code email}) while declaring abstract membership rules ({@link #getCustomerType()},
 * {@link #getDiscountRate()}, {@link #hasVipAccess()}) for concrete subclasses.</p>
 */
public abstract class Customer {

    private final String customerId;
    private String fullName;
    private String phoneNumber;
    private String email;

    /**
     * Constructs a new {@code Customer} with validated contact information.
     *
     * @param customerId  unique non-blank customer identifier
     * @param fullName    non-blank customer full name
     * @param phoneNumber non-blank phone number
     * @param email       valid email address containing '@'
     */
    protected Customer(String customerId, String fullName, String phoneNumber, String email) {
        if (customerId == null || customerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer ID cannot be null or blank.");
        }
        this.customerId = customerId.trim();
        setFullName(fullName);
        setPhoneNumber(phoneNumber);
        setEmail(email);
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getFullName() {
        return fullName;
    }

    /**
     * Updates the customer's full name.
     *
     * <p><b>OOP Pillar — Encapsulation:</b> Prevents null or blank names.</p>
     *
     * @param fullName non-blank full name
     */
    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer full name cannot be null or blank.");
        }
        this.fullName = fullName.trim();
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Updates the customer's phone number.
     *
     * <p><b>OOP Pillar — Encapsulation:</b> Ensures a non-blank phone number is stored.</p>
     *
     * @param phoneNumber non-blank phone number
     */
    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be null or blank.");
        }
        this.phoneNumber = phoneNumber.trim();
    }

    public String getEmail() {
        return email;
    }

    /**
     * Updates the customer's email address after basic format validation.
     *
     * <p><b>OOP Pillar — Encapsulation:</b> Protects contact integrity with format checks.</p>
     *
     * @param email valid email address containing '@'
     */
    public void setEmail(String email) {
        if (email == null || !email.contains("@") || email.trim().length() < 5) {
            throw new IllegalArgumentException("Invalid email address: " + email);
        }
        this.email = email.trim();
    }

    /**
     * Returns the customer tier/category label.
     *
     * <p><b>OOP Pillar — Abstraction &amp; Polymorphism:</b> Implemented by each concrete customer type.</p>
     *
     * @return customer category name
     */
    public abstract String getCustomerType();

    /**
     * Returns the discount rate applied to reservation fees (between 0.0 and 1.0).
     *
     * <p><b>OOP Pillar — Abstraction &amp; Polymorphism:</b> Enables polymorphic fee calculation
     * without checking concrete customer types.</p>
     *
     * @return discount rate in range [0.0, 1.0)
     */
    public abstract double getDiscountRate();

    /**
     * Indicates whether this customer is eligible to reserve VIP tables.
     *
     * <p><b>OOP Pillar — Abstraction &amp; Polymorphism:</b> Enforces tier-based access rules.</p>
     *
     * @return {@code true} if VIP tables can be reserved by this customer
     */
    public abstract boolean hasVipAccess();

    /**
     * Returns a formatted summary of the customer profile.
     *
     * @return human-readable customer summary
     */
    public String getSummary() {
        return String.format("%s (%s) [%s | Discount: %.0f%% | VIP Access: %s]",
                fullName, customerId, getCustomerType(), getDiscountRate() * 100, hasVipAccess() ? "Yes" : "No");
    }

    @Override
    public String toString() {
        return getSummary();
    }
}
