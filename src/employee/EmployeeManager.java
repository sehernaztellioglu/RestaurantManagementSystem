package employee;

import java.util.ArrayList;

public class EmployeeManager {

    private ArrayList<Employee> employees;

    public EmployeeManager() {
        this.employees = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }


    public Employee findEmployee(int id) {
        for (Employee employee : employees) {
            if (employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }

    public void removeEmployee(int id) {
        Employee employee = findEmployee(id);

        if (employee == null) {
            throw new IllegalArgumentException("Employee not found");
        }

        employees.remove(employee);
    }

    public void displayEmployees() {
        for (Employee employee : employees) {
            System.out.println(employee.getId() + " - "
                    + employee.getFullName() + " - "
                    + employee.getRole() + " - "
                    + employee.getSalary() + " TL");
        }
    }
    public ArrayList<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }
}
