package employee;

public abstract class Person {
    private int id;
    private String name;
    private String surname;
    private String phoneNumber;

    public Person(String phoneNumber, String surname, String name, int id) {
        this.phoneNumber = phoneNumber;
        this.surname = surname;
        this.name = name;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getFullName() {
        return name + " " + surname;
    }
}
