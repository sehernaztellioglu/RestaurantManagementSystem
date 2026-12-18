package reservation;

import employee.Person;

public class Customer extends Person {

    public Customer(String phoneNumber, String surname, String name, int id) {
        super(phoneNumber, surname, name, id);
    }

    @Override
    public String toString() {
        return "Customer ID: " + getId()
                + " | Name: " + getFullName()
                + " | Phone: " + getPhoneNumber();
    }


}