package com.restaurant.reservation.model;

import com.restaurant.reservation.exception.TableNotAvailableException;

import java.util.ArrayList;
import java.util.List;

/**
 * Restoran bilgilerini ve restorana ait masaları yöneten sınıftır.
 * OOP: Inheritance (BaseEntity'den kalıtım), Encapsulation (masa listesinin kopyasını döndürür)
 * ve Method Overloading (masa numarasına veya ID'ye göre arama yapan findTable metotları).
 */
public class Restaurant extends BaseEntity {

    private String name;
    private String address;
    private final List<Table> tables;

    public Restaurant(String id, String name, String address) {
        super(id);
        setName(name);
        setAddress(address);
        this.tables = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Restaurant name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Restaurant address cannot be empty.");
        }
        this.address = address.trim();
    }

    /**
     * Aynı masa numarası yoksa yeni masayı restorana ekler.
     */
    public void addTable(Table table) {
        if (table == null) {
            throw new IllegalArgumentException("Table cannot be null.");
        }
        if (findTable(table.getTableNumber()) != null) {
            throw new TableNotAvailableException("Table #" + table.getTableNumber() + " already exists.");
        }
        tables.add(table);
    }

    /**
     * Masa listesinin kopyasını döndürür.
     * OOP: Encapsulation (dışarıdan orijinal listenin doğrudan değiştirilmesini engeller).
     */
    public List<Table> getTables() {
        return new ArrayList<>(tables);
    }

    /**
     * Masa numarasına göre masayı bulur.
     * OOP: Method Overloading (String parametre alan findTable metoduyla aşırı yüklenmiştir).
     */
    public Table findTable(int tableNumber) {
        for (Table table : tables) {
            if (table.getTableNumber() == tableNumber) {
                return table;
            }
        }
        return null;
    }

    /**
     * Masa ID'sine göre masayı bulur.
     * OOP: Method Overloading (int parametre alan findTable metoduyla aşırı yüklenmiştir).
     */
    public Table findTable(String tableId) {
        if (tableId == null) {
            return null;
        }
        for (Table table : tables) {
            if (table.getId().equals(tableId)) {
                return table;
            }
        }
        return null;
    }

    @Override
    public String getSummary() {
        return String.format("Restaurant %s (ID: %s | Address: %s | Tables: %d)",
                name, getId(), address, tables.size());
    }
}
