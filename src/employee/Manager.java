package employee;

public class Manager extends Employee {


    public Manager(String phoneNumber, String surname, String name, int id, double salary, String shift) {
        super(phoneNumber, surname, name, id, salary, shift);
    }

    @Override
    public String getRole() {
        return "Manager";
    }
}
