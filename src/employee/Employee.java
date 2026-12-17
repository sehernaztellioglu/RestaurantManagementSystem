package employee;

public abstract class Employee extends Person {
    private double salary;
    private String shift;

    public Employee(String phoneNumber, String surname, String name, int id, double salary, String shift) {
        super(phoneNumber, surname, name, id);
        this.salary = salary;
        this.shift = shift;
    }


    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getShift() {
        return shift;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }


    public abstract String getRole();
}

