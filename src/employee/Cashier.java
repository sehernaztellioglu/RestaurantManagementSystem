package employee;

public class Cashier extends Employee {

    public Cashier(String phoneNumber, String surname, String name, int id, double salary, String shift) {
        super(phoneNumber, surname, name, id, salary, shift);
    }

    @Override
    public String getRole() {
        return "Cashier";
    }

}
