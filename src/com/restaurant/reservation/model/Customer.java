package com.restaurant.reservation.model;

/**
 * Restoranda rezervasyon yapan müşteriyi temsil eder.
 * OOP: Inheritance (BaseEntity'den kalıtım) ve Encapsulation (ad ve telefon doğrulaması).
 */
public class Customer extends BaseEntity {

    private String fullName;
    private String phoneNumber;

    public Customer(String id, String fullName, String phoneNumber) {
        super(id);
        setFullName(fullName);
        setPhoneNumber(phoneNumber);
    }

    public String getFullName() {
        return fullName;
    }

    /**
     * Müşterinin adını günceller.
     * OOP: Encapsulation (boş veya null isim girilmesini engeller).
     */
    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be empty.");
        }
        this.fullName = fullName.trim();
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Müşterinin telefon numarasını günceller.
     * OOP: Encapsulation (boş veya null telefon girilmesini engeller).
     */
    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty.");
        }
        this.phoneNumber = phoneNumber.trim();
    }

    @Override
    public String getSummary() {
        return String.format("Customer %s (ID: %s | Phone: %s)", fullName, getId(), phoneNumber);
    }
}
