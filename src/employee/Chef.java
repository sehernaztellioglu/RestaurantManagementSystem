package employee;

public class Chef extends Employee {

    public Chef(String phoneNumber, String surname, String name, int id, double salary, String shift) {
        super(phoneNumber, surname, name, id, salary, shift);
    }

    @Override
    public String getRole() {
        return "Chef";
    }
}
