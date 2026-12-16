package com.restaurant.reservation.model;

/**
 * Rezerve edilebilen ve sonrasında boşa çıkarılabilen nesneler için arayüz sözleşmesidir.
 * OOP: Abstraction (ne yapılacağını tanımlar, nasıl yapılacağını uygulayan sınıfa bırakır).
 */
public interface Reservable {

    boolean isAvailable();

    void reserve();

    void release();
}
