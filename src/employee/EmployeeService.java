package employee;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class EmployeeService {

    private final List<Employee> employees = new ArrayList<>();
    private final Path file;
    private int counter = 0;

    public EmployeeService(String fileName) {
        this.file = Paths.get(fileName);
        load();
    }

    // ---------- CRUD ----------
    public Employee addEmployee(String name, String phone, String email, Role role,
                                double salary, String shift) {
        counter++;
        String id = String.format("E%03d", counter);
        Employee e = new Employee(id, name, phone, email, role, salary, LocalDate.now(), shift);
        employees.add(e);
        save();
        return e;
    }

    public Optional<Employee> findById(String id) {
        return employees.stream()
                .filter(e -> e.getId().equalsIgnoreCase(id))
                .findFirst();
    }

    public List<Employee> getAll() {
        return new ArrayList<>(employees);
    }

    public List<Employee> searchByName(String keyword) {
        String k = keyword.toLowerCase();
        return employees.stream()
                .filter(e -> e.getName().toLowerCase().contains(k))
                .collect(Collectors.toList());
    }

    public List<Employee> findByRole(Role role) {
        return employees.stream()
                .filter(e -> e.getRole() == role)
                .collect(Collectors.toList());
    }

    public boolean updateEmployee(String id, String name, String phone, String email,
                                  Role role, Double salary, String shift) {
        Optional<Employee> opt = findById(id);
        if (opt.isEmpty()) return false;
        Employee e = opt.get();
        if (name != null && !name.isBlank()) e.setName(name);
        if (phone != null && !phone.isBlank()) e.setPhone(phone);
        if (email != null && !email.isBlank()) e.setEmail(email);
        if (role != null) e.setRole(role);
        if (salary != null) e.setSalary(salary);
        if (shift != null && !shift.isBlank()) e.setShift(shift);
        save();
        return true;
    }

    public boolean removeEmployee(String id) {
        boolean removed = employees.removeIf(e -> e.getId().equalsIgnoreCase(id));
        if (removed) save();
        return removed;
    }

    public boolean setActive(String id, boolean active) {
        Optional<Employee> opt = findById(id);
        if (opt.isEmpty()) return false;
        opt.get().setActive(active);
        save();
        return true;
    }

    // ---------- Attendance & payroll ----------
    public boolean markAttendance(String id) {
        Optional<Employee> opt = findById(id);
        if (opt.isEmpty() || !opt.get().isActive()) return false;
        opt.get().markPresent();
        save();
        return true;
    }

    public double totalMonthlyPayroll() {
        return employees.stream()
                .filter(Employee::isActive)
                .mapToDouble(Employee::getSalary)
                .sum();
    }

    // ---------- File storage ----------
    private void save() {
        List<String> lines = employees.stream().map(Employee::toCsv).collect(Collectors.toList());
        try {
            Files.write(file, lines);
        } catch (IOException ex) {
            System.out.println("Could not save employees: " + ex.getMessage());
        }
    }

    private void load() {
        if (!Files.exists(file)) return;
        try {
            for (String line : Files.readAllLines(file)) {
                if (line.isBlank()) continue;
                Employee e = Employee.fromCsv(line);
                employees.add(e);
                int num = Integer.parseInt(e.getId().substring(1));
                if (num > counter) counter = num;
            }
        } catch (Exception ex) {
            System.out.println("Could not load employees: " + ex.getMessage());
        }
    }
}
