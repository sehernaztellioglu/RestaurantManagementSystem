package reservation;
import exceptions.TableUnavailableException;
import restaurant.Table;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class ReservationManager {

    private ArrayList<Reservation> reservations;
    private int nextReservationId;

    public ReservationManager() {
        this.reservations = new ArrayList<>();
        this.nextReservationId = 1;
    }

    public Reservation createReservation(Customer customer, Table table,
                                         int guestCount, LocalDateTime time)
            throws TableUnavailableException {

        if (guestCount <= 0 || guestCount > table.getCapacity()) {
            throw new IllegalArgumentException("Invalid guest count");
        }

        for (Reservation reservation : reservations) {
            if (!reservation.isCancelled()
                    && reservation.getTable().getTableId() == table.getTableId()
                    && reservation.getReservationTime().equals(time)) {

                throw new TableUnavailableException("Table is already reserved");
            }
        }

        Reservation reservation = new Reservation(
                nextReservationId, customer, table, guestCount, time);

        reservations.add(reservation);
        nextReservationId++;

        return reservation;
    }

    public Reservation findReservation(int reservationId) {
        for (Reservation reservation : reservations) {
            if (reservation.getReservationId() == reservationId) {
                return reservation;
            }
        }
        return null;
    }

    public void cancelReservation(int reservationId) {
        Reservation reservation = findReservation(reservationId);

        if (reservation == null) {
            throw new IllegalArgumentException("Reservation not found");
        }

        if (reservation.isCancelled()) {
            throw new IllegalStateException("Reservation already cancelled");
        }

        reservation.cancel();
    }

    public void displayReservations() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }

        for (Reservation reservation : reservations) {
            System.out.println(reservation);
            System.out.println("----------------");
        }
    }


    public ArrayList<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }



}
