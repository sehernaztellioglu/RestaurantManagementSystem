package restaurant;

public class Table {

    private int tableId;
    private int capacity;
    private boolean occupied;

    public Table(int tableId, int capacity) {
        this.tableId = tableId;
        this.capacity = capacity;
        this.occupied = false;
    }

    public int getTableId() {
        return tableId;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void occupy() {
        this.occupied = true;
    }

    public void release() {
        this.occupied = false;
    }

    public boolean canAccommodate(int guestCount) {
        return !occupied && guestCount > 0 && guestCount <= capacity;
    }

    @Override
    public String toString() {
        return "Table ID: " + tableId
                + " | Capacity: " + capacity
                + " | Occupied: " + occupied;
    }
}
