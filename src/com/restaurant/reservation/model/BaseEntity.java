package com.restaurant.reservation.model;

/**
 * Rezervasyon modülündeki tüm ana varlıkların ortak soyut üst sınıfıdır.
 * Ortak id alanını tek bir yerde tutar ve alt sınıfları özet bilgisi yazmaya zorlar.
 * OOP: Abstraction (abstract sınıf) ve Encapsulation (private id alanı).
 */
public abstract class BaseEntity {

    private final String id;

    protected BaseEntity(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be null or empty.");
        }
        this.id = id.trim();
    }

    public String getId() {
        return id;
    }

    /**
     * Nesnenin okunabilir kısa özetini döndürür.
     * OOP: Abstraction ve Polymorphism (her alt sınıf bu metodu kendine göre override eder).
     */
    public abstract String getSummary();

    @Override
    public String toString() {
        return getSummary();
    }
}
