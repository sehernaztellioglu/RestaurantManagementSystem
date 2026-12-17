package reservation;
import restaurant.Table;
import java.time.LocalDateTime;

public class Reservation {

    private int reservationId;
    private Customer customer;
    private Table table;
    private int guestCount;
    private LocalDateTime reservationTime;
    private boolean cancelled;


    public Reservation(int reservationId, Customer customer, Table table,
                       int guestCount, LocalDateTime reservationTime) {
        this.reservationId = reservationId;
        this.customer = customer;
        this.table = table;
        this.guestCount = guestCount;
        this.reservationTime = reservationTime;
        this.cancelled = false;
    }

    public int getReservationId() {
        return reservationId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Table getTable() {
        return table;
    }

    public int getGuestCount() {
        return guestCount;
    }

    public LocalDateTime getReservationTime() {
        return reservationTime;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void cancel() {
        this.cancelled = true;
    }

    @Override
    public String toString() {
        return "Reservation ID: " + reservationId
                + "\nCustomer: " + customer.getFullName()
                + "\nTable ID: " + table.getTableId()
                + "\nGuest Count: " + guestCount
                + "\nReservation Time: " + reservationTime
                + "\nCancelled: " + cancelled;
    }


}
