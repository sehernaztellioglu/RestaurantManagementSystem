package restaurant;
import exceptions.TableUnavailableException;
import reservation.ReservationManager;
import reservation.Customer;
import reservation.Reservation;
import java.time.LocalDateTime;

public class RestaurantManager {

    private Restaurant restaurant;
    private ReservationManager reservationManager;

    public RestaurantManager(Restaurant restaurant,
                             ReservationManager reservationManager) {
        this.restaurant = restaurant;
        this.reservationManager = reservationManager;
    }

    public void seatCustomer(int tableId, int guestCount)
            throws TableUnavailableException {
        Table table = restaurant.findTable(tableId);

        if (table == null) {
            throw new IllegalArgumentException("Table not found");
        }

        if (!table.canAccommodate(guestCount)) {
            throw new TableUnavailableException("Table is unavailable");
        }

        table.occupy();
    }

    public void releaseTable(int tableId) {
        Table table = restaurant.findTable(tableId);

        if (table == null) {
            throw new IllegalArgumentException("Table not found");
        }

        if (!table.isOccupied()) {
            throw new IllegalStateException("Table is already empty");
        }

        table.release();
    }

    public Reservation makeReservation(Customer customer, int tableId,
                                       int guestCount, LocalDateTime time)
            throws TableUnavailableException {
        Table table = restaurant.findTable(tableId);

        if (table == null) {
            throw new IllegalArgumentException("Table not found");
        }

        return reservationManager.createReservation(
                customer, table, guestCount, time);
    }

}
