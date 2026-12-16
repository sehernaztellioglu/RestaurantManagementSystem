package employee;


public class Waiter extends Employee {

    public Waiter(String phoneNumber, String surname, String name, int id, double salary, String shift) {
        super(phoneNumber, surname, name, id, salary, shift);
    }

    @Override
    public String getRole() {
        return "Waiter";
    }

}