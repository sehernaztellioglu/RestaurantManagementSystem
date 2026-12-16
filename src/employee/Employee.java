package employee;

import java.time.LocalDate;

public class Employee {
    private final String id;
    private String name;
    private String phone;
    private String email;
    private Role role;
    private double salary;
    private LocalDate hireDate;
    private String shift;      // e.g. "Morning", "Evening", "Night"
    private boolean active;
    private int daysPresent;

    public Employee(String id, String name, String phone, String email, Role role,
                    double salary, LocalDate hireDate, String shift) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.role = role;
        this.salary = salary;
        this.hireDate = hireDate;
        this.shift = shift;
        this.active = true;
        this.daysPresent = 0;
    }

    // ---------- Getters ----------
    public String getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public Role getRole() { return role; }
    public double getSalary() { return salary; }
    public LocalDate getHireDate() { return hireDate; }
    public String getShift() { return shift; }
    public boolean isActive() { return active; }
    public int getDaysPresent() { return daysPresent; }

    // ---------- Setters ----------
    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }
    public void setRole(Role role) { this.role = role; }
    public void setSalary(double salary) { this.salary = salary; }
    public void setShift(String shift) { this.shift = shift; }
    public void setActive(boolean active) { this.active = active; }

    public void markPresent() { this.daysPresent++; }

    // ---------- CSV (for saving to a file) ----------
    private static String clean(String s) {
        return s == null ? "" : s.replace(",", " ").replace("\n", " ");
    }

    public String toCsv() {
        return String.join(",",
                id, clean(name), clean(phone), clean(email), role.name(),
                String.valueOf(salary), hireDate.toString(), clean(shift),
                String.valueOf(active), String.valueOf(daysPresent));
    }

    public static Employee fromCsv(String line) {
        String[] p = line.split(",", -1);
        Employee e = new Employee(p[0], p[1], p[2], p[3], Role.valueOf(p[4]),
                Double.parseDouble(p[5]), LocalDate.parse(p[6]), p[7]);
        e.active = Boolean.parseBoolean(p[8]);
        e.daysPresent = Integer.parseInt(p[9]);
        return e;
    }

    @Override
    public String toString() {
        return String.format("%-6s | %-18s | %-8s | %-12s | %9.2f | %-10s | %-8s | %s | days: %d",
                id, name, role, phone, salary, hireDate, shift,
                active ? "ACTIVE" : "INACTIVE", daysPresent);
    }
}
