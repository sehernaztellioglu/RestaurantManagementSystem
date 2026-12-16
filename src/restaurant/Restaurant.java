package restaurant;
import java.util.ArrayList;

public class Restaurant {

    private String name;
    private String address;
    private ArrayList<Table> tables;


    public Restaurant(String name, String address) {
        this.name = name;
        this.address = address;
        this.tables = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public ArrayList<Table> getTables() {
        return new ArrayList<>(tables);
    }

    public void addTable(Table table) {
        tables.add(table);
    }
    public Table findTable(int tableId) {
        for (Table table : tables) {
            if (table.getTableId() == tableId) {
                return table;
            }
        }
        return null;
    }

    public void removeTable(int tableId) {
        Table table = findTable(tableId);

        if (table == null) {
            throw new IllegalArgumentException("Table not found");
        }

        if (table.isOccupied()) {
            throw new IllegalStateException("Table is occupied");
        }

        tables.remove(table);
    }
    public void displayTables() {
        if (tables.isEmpty()) {
            System.out.println("No tables found.");
            return;
        }

        for (Table table : tables) {
            System.out.println(table);
        }
    }
}
