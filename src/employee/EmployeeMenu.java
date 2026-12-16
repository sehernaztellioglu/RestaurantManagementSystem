package employee;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class EmployeeMenu {

    private final EmployeeService service = new EmployeeService("employees.csv");
    private final Scanner in = new Scanner(System.in);

    /** Call this from your team's main menu, or run main() below to test alone. */
    public void start() {
        boolean running = true;
        while (running) {
            System.out.println("\n===== EMPLOYEE MANAGEMENT =====");
            System.out.println("1. Add employee");
            System.out.println("2. View all employees");
            System.out.println("3. Search by name");
            System.out.println("4. View by role");
            System.out.println("5. Update employee");
            System.out.println("6. Activate / deactivate employee");
            System.out.println("7. Remove employee");
            System.out.println("8. Mark attendance");
            System.out.println("9. Total monthly payroll");
            System.out.println("0. Back / Exit");
            System.out.print("Choose: ");

            switch (in.nextLine().trim()) {
                case "1": addEmployee(); break;
                case "2": printList(service.getAll()); break;
                case "3": search(); break;
                case "4": viewByRole(); break;
                case "5": update(); break;
                case "6": toggleActive(); break;
                case "7": remove(); break;
                case "8": attendance(); break;
                case "9": System.out.printf("Total payroll (active staff): %.2f%n",
                        service.totalMonthlyPayroll()); break;
                case "0": running = false; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    // ---------- Actions ----------
    private void addEmployee() {
        System.out.print("Name: ");
        String name = in.nextLine().trim();
        if (name.isEmpty()) { System.out.println("Name is required."); return; }
        System.out.print("Phone: ");
        String phone = in.nextLine().trim();
        System.out.print("Email: ");
        String email = in.nextLine().trim();
        Role role = readRole();
        if (role == null) return;
        Double salary = readDouble("Salary: ");
        if (salary == null) return;
        System.out.print("Shift (Morning/Evening/Night): ");
        String shift = in.nextLine().trim();

        Employee e = service.addEmployee(name, phone, email, role, salary, shift);
        System.out.println("Added: " + e);
    }

    private void search() {
        System.out.print("Name to search: ");
        printList(service.searchByName(in.nextLine().trim()));
    }

    private void viewByRole() {
        Role role = readRole();
        if (role != null) printList(service.findByRole(role));
    }

    private void update() {
        System.out.print("Employee ID: ");
        String id = in.nextLine().trim();
        Optional<Employee> opt = service.findById(id);
        if (opt.isEmpty()) { System.out.println("Not found."); return; }
        System.out.println("Current: " + opt.get());
        System.out.println("Leave blank to keep the current value.");

        System.out.print("New name: ");
        String name = in.nextLine();
        System.out.print("New phone: ");
        String phone = in.nextLine();
        System.out.print("New email: ");
        String email = in.nextLine();
        System.out.print("New role (" + java.util.Arrays.toString(Role.values()) + "): ");
        String roleStr = in.nextLine().trim();
        Role role = null;
        if (!roleStr.isEmpty()) {
            try { role = Role.valueOf(roleStr.toUpperCase()); }
            catch (IllegalArgumentException ex) { System.out.println("Invalid role, keeping old one."); }
        }
        System.out.print("New salary: ");
        String salStr = in.nextLine().trim();
        Double salary = null;
        if (!salStr.isEmpty()) {
            try { salary = Double.parseDouble(salStr); }
            catch (NumberFormatException ex) { System.out.println("Invalid salary, keeping old one."); }
        }
        System.out.print("New shift: ");
        String shift = in.nextLine();

        service.updateEmployee(id, name, phone, email, role, salary, shift);
        System.out.println("Updated.");
    }

    private void toggleActive() {
        System.out.print("Employee ID: ");
        String id = in.nextLine().trim();
        Optional<Employee> opt = service.findById(id);
        if (opt.isEmpty()) { System.out.println("Not found."); return; }
        boolean newState = !opt.get().isActive();
        service.setActive(id, newState);
        System.out.println(opt.get().getName() + " is now " + (newState ? "ACTIVE" : "INACTIVE"));
    }

    private void remove() {
        System.out.print("Employee ID to remove: ");
        String id = in.nextLine().trim();
        System.out.println(service.removeEmployee(id) ? "Removed." : "Not found.");
    }

    private void attendance() {
        System.out.print("Employee ID: ");
        String id = in.nextLine().trim();
        System.out.println(service.markAttendance(id)
                ? "Attendance recorded."
                : "Not found or employee is inactive.");
    }

    // ---------- Helpers ----------
    private void printList(List<Employee> list) {
        if (list.isEmpty()) { System.out.println("No employees found."); return; }
        System.out.println("ID     | Name               | Role     | Phone        | Salary    | Hired      | Shift    | Status | Attendance");
        list.forEach(System.out::println);
    }

    private Role readRole() {
        System.out.print("Role " + java.util.Arrays.toString(Role.values()) + ": ");
        try {
            return Role.valueOf(in.nextLine().trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            System.out.println("Invalid role.");
            return null;
        }
    }

    private Double readDouble(String prompt) {
        System.out.print(prompt);
        try {
            return Double.parseDouble(in.nextLine().trim());
        } catch (NumberFormatException ex) {
            System.out.println("Invalid number.");
            return null;
        }
    }

    // Run this file alone to test your module
    public static void main(String[] args) {
        new EmployeeMenu().start();
    }
}
