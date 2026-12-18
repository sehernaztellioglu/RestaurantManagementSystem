import exceptions.InsufficientStockException;
import menu.Menu;
import menu.MenuManager;
import inventory.Inventory;
import inventory.StockManager;
import java.util.Scanner;
import order.OrderManager;
import kitchen.Kitchen;
import restaurant.Restaurant;
import restaurant.RestaurantManager;
import restaurant.Table;
import reservation.ReservationManager;
import employee.EmployeeManager;
import payment.PaymentManager;
import report.ReportManager;
import payment.Bill;
import report.DailySalesReport;
import java.time.LocalDate;
import java.util.ArrayList;
import order.Order;
import menu.MenuItem;
import exceptions.MenuItemNotFoundException;
import reservation.Customer;
import reservation.Reservation;
import exceptions.TableUnavailableException;
import java.time.LocalDateTime;
import employee.Employee;
import employee.Manager;
import employee.Waiter;
import employee.Chef;
import employee.Cashier;
import payment.Payment;
import payment.CashPayment;
import payment.CardPayment;




public class Main {


    private static int readInt(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    private static double readDouble(Scanner scanner) {
        while (true) {
            try {
                double value = Double.parseDouble(
                        scanner.nextLine().trim().replace(',', '.'));

                if (Double.isFinite(value)) {
                    return value;
                }

            } catch (NumberFormatException e) {
                // Ask for input again
            }

            System.out.print("Please enter a valid number: ");
        }
    }


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Menu menu = new Menu("Restaurant Menu");        MenuManager menuManager = new MenuManager(menu, scanner);
        menuManager.loadDefaultMenu();

        Inventory inventory = new Inventory();
        StockManager stockManager = new StockManager(inventory, menu, scanner);
        stockManager.loadDefaultStock();

        OrderManager orderManager = new OrderManager();
        Kitchen kitchen = new Kitchen(orderManager, stockManager);

        Restaurant restaurant = new Restaurant("Bosphorus Restaurant", "Istanbul");

        ReservationManager reservationManager = new ReservationManager();

        RestaurantManager restaurantManager =
                new RestaurantManager(restaurant, reservationManager);


        restaurant.addTable(new Table(1, 2));
        restaurant.addTable(new Table(2, 4));
        restaurant.addTable(new Table(3, 4));
        restaurant.addTable(new Table(4, 6));


        EmployeeManager employeeManager = new EmployeeManager();
        PaymentManager paymentManager = new PaymentManager();

        ReportManager reportManager = new ReportManager();

        ArrayList<Bill> bills = new ArrayList<>();

        boolean running = true;

        while (running) {
            System.out.println("\n===== RESTAURANT MANAGEMENT SYSTEM =====");
            System.out.println("1. Menu Management");
            System.out.println("2. Stock Management");
            System.out.println("3. Order Management");
            System.out.println("4. Kitchen Management");
            System.out.println("5. Reservation Management");
            System.out.println("6. Employee Management");
            System.out.println("7. Payment Management");
            System.out.println("8. Reports");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            int choice = readInt(scanner);


            switch (choice) {
                case 1:
                    menuManager.run();
                    break;

                case 2:
                    stockManager.run();
                    break;

                case 3:
                    System.out.println("1. Create Order");
                    System.out.println("2. Display Orders");
                    System.out.println("3. Cancel Order");
                    System.out.println("0. Back");

                    System.out.print("Enter your choice: ");
                    int orderChoice = readInt(scanner);


                    if (orderChoice == 1) {
                        restaurant.displayTables();

                        System.out.print("Enter table ID: ");
                        int tableId = readInt(scanner);

                        if (restaurant.findTable(tableId) == null) {
                            System.out.println("Table not found!");
                        } else {
                                Order order = orderManager.createOrder(tableId);

                                while (true) {
                                    System.out.println(menu);

                                    System.out.print("Enter product name (0 to finish): ");
                                    String productName = scanner.nextLine();

                                    if (productName.equals("0")) {
                                        break;
                                    }

                                    System.out.print("Enter quantity: ");
                                    int quantity = readInt(scanner);

                                    try {
                                        MenuItem item = menu.findItem(productName);
                                        order.addItem(item, quantity);
                                        System.out.println("Product added!");

                                    } catch (MenuItemNotFoundException | IllegalArgumentException e) {
                                        System.out.println(e.getMessage());
                                    }
                                }

                                System.out.println(order);
                            }
                        }

                    else if (orderChoice == 2) {
                        orderManager.displayOrders();
                    }

                    else if (orderChoice == 3) {
                        System.out.print("Enter order ID: ");
                        int orderId = readInt(scanner);

                        try {
                            orderManager.cancelOrder(orderId);
                            System.out.println("Order cancelled!");

                        } catch (IllegalArgumentException | IllegalStateException e) {
                            System.out.println(e.getMessage());
                        }
                    }


                    break;

                case 4:
                    System.out.println("1. Display Pending Orders");
                    System.out.println("2. Start Preparing");
                    System.out.println("3. Mark as Ready");
                    System.out.println("4. Mark as Served");
                    System.out.println("0. Back");

                    System.out.print("Enter your choice: ");
                    int kitchenChoice = readInt(scanner);

                    try {
                        if (kitchenChoice == 1) {
                            kitchen.displayPendingOrders();

                        } else if (kitchenChoice >= 2 && kitchenChoice <= 4) {
                            System.out.print("Enter order ID: ");
                            int orderId = readInt(scanner);

                            if (kitchenChoice == 2) {
                                kitchen.startPreparing(orderId);

                            } else if (kitchenChoice == 3) {
                                kitchen.markAsReady(orderId);

                            } else {
                                kitchen.markAsServed(orderId);
                            }

                            System.out.println("Order status updated!");
                        }

                    } catch (InsufficientStockException |
                             IllegalArgumentException | IllegalStateException e) {
                        System.out.println(e.getMessage());
                    }

                    break;

                case 5:
                    System.out.println("1. Make Reservation");
                    System.out.println("2. Display Reservations");
                    System.out.println("3. Cancel Reservation");
                    System.out.println("4. Display Tables");
                    System.out.println("5. Seat Customer");
                    System.out.println("6. Release Table");
                    System.out.println("0. Back");

                    System.out.print("Enter your choice: ");
                    int reservationChoice = readInt(scanner);

                    if (reservationChoice == 1) {
                        try {
                            System.out.print("Customer ID: ");
                            int customerId = readInt(scanner);

                            System.out.print("Name: ");
                            String name = scanner.nextLine();

                            System.out.print("Surname: ");
                            String surname = scanner.nextLine();

                            System.out.print("Phone number: ");
                            String phone = scanner.nextLine();

                            Customer customer = new Customer(
                                    phone, surname, name, customerId);

                            restaurant.displayTables();

                            System.out.print("Table ID: ");
                            int tableId = readInt(scanner);

                            System.out.print("Guest count: ");
                            int guestCount = readInt(scanner);

                            System.out.print("Date and time (2026-12-20T19:00): ");
                            LocalDateTime time = LocalDateTime.parse(scanner.nextLine());

                            Reservation reservation = restaurantManager.makeReservation(
                                    customer, tableId, guestCount, time);

                            System.out.println("Reservation created!");
                            System.out.println(reservation);

                        } catch (TableUnavailableException | IllegalArgumentException |
                                 java.time.format.DateTimeParseException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    else if (reservationChoice == 2) {
                        reservationManager.displayReservations();
                    }

                    else if (reservationChoice == 3) {


                        try {
                            System.out.print("Enter reservation ID: ");
                            int reservationId = readInt(scanner);

                            reservationManager.cancelReservation(reservationId);
                            System.out.println("Reservation cancelled!");

                        } catch (IllegalArgumentException | IllegalStateException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    else if (reservationChoice == 4) {
                        restaurant.displayTables();
                    }

                    else if (reservationChoice == 5) {
                        try {
                            System.out.print("Enter table ID: ");
                            int tableId = readInt(scanner);

                            System.out.print("Enter guest count: ");
                            int guestCount = readInt(scanner);

                            restaurantManager.seatCustomer(tableId, guestCount);
                            System.out.println("Customer seated!");

                        } catch (TableUnavailableException | IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    else if (reservationChoice == 6) {
                        try {
                            System.out.print("Enter table ID: ");
                            int tableId = readInt(scanner);

                            restaurantManager.releaseTable(tableId);
                            System.out.println("Table released!");

                        } catch (IllegalArgumentException | IllegalStateException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    break;

                case 6:
                    System.out.println("1. Add Employee");
                    System.out.println("2. Display Employees");
                    System.out.println("3. Remove Employee");
                    System.out.println("0. Back");

                    System.out.print("Enter your choice: ");
                    int employeeChoice = readInt(scanner);

                    if (employeeChoice == 1) {
                        System.out.print("Employee ID: ");
                        int id = readInt(scanner);

                        System.out.print("Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Surname: ");
                        String surname = scanner.nextLine();

                        System.out.print("Phone number: ");
                        String phone = scanner.nextLine();

                        System.out.print("Salary: ");
                        double salary = readDouble(scanner);

                        System.out.print("Shift: ");
                        String shift = scanner.nextLine();

                        System.out.println("1. Manager");
                        System.out.println("2. Waiter");
                        System.out.println("3. Chef");
                        System.out.println("4. Cashier");

                        int role = readInt(scanner);

                        Employee employee = null;

                        switch (role) {
                            case 1:
                                employee = new Manager(phone, surname, name, id, salary, shift);
                                break;
                            case 2:
                                employee = new Waiter(phone, surname, name, id, salary, shift);
                                break;
                            case 3:
                                employee = new Chef(phone, surname, name, id, salary, shift);
                                break;
                            case 4:
                                employee = new Cashier(phone, surname, name, id, salary, shift);
                                break;
                        }

                        if (employee != null) {
                            employeeManager.addEmployee(employee);
                            System.out.println("Employee added!");
                        }
                    }

                    else if (employeeChoice == 2) {
                        employeeManager.displayEmployees();
                    }

                    else if (employeeChoice == 3) {
                        try {
                            System.out.print("Employee ID: ");
                            int id = readInt(scanner);

                            employeeManager.removeEmployee(id);
                            System.out.println("Employee removed!");

                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    break;

                case 7:
                    System.out.println("1. Process Payment");
                    System.out.println("2. Display Bills");
                    System.out.println("0. Back");

                    System.out.print("Enter your choice: ");
                    int paymentChoice = readInt(scanner);


                    if (paymentChoice == 1) {
                        try {
                            orderManager.displayOrders();

                            System.out.print("Enter order ID: ");
                            int orderId = readInt(scanner);

                            Order order = orderManager.findOrder(orderId);

                            if (order == null) {
                                throw new IllegalArgumentException("Order not found!");
                            }

                            double total = order.calculateTotal();

                            System.out.println("Total: " + total + " TL");
                            System.out.println("1. Cash");
                            System.out.println("2. Card");

                            int method = readInt(scanner);

                            Payment payment;

                            if (method == 1) {
                                System.out.print("Received amount: ");
                                double received = readDouble(scanner);

                                payment = new CashPayment(total, received);

                            } else if (method == 2) {
                                System.out.print("Card holder: ");
                                String holder = scanner.nextLine();

                                System.out.print("Last four digits: ");
                                String digits = scanner.nextLine();

                                payment = new CardPayment(total, holder, digits);

                            } else {
                                throw new IllegalArgumentException("Invalid payment method!");
                            }

                            paymentManager.processPayment(order, payment);

                            Bill bill = paymentManager.createBill(
                                    bills.size() + 1, order, payment);

                            bills.add(bill);
                            bill.printBill();

                        } catch (IllegalArgumentException | IllegalStateException e) {
                            System.out.println(e.getMessage());
                        }
                    }

                    else if (paymentChoice == 2) {
                        if (bills.isEmpty()) {
                            System.out.println("No bills found.");
                        } else {
                            for (Bill bill : bills) {
                                bill.printBill();
                            }
                        }
                    }

                    break;


                case 8:
                    int totalOrders = 0;
                    double totalRevenue = 0;

                    for (Bill bill : bills) {
                        if (bill.getDate().equals(LocalDate.now())) {
                            totalOrders++;
                            totalRevenue += bill.getPayment().getAmount();
                        }
                    }

                    DailySalesReport dailyReport = new DailySalesReport(
                            LocalDate.now(), totalOrders, totalRevenue);

                    dailyReport.generateReport();

                    break;


                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        }





    }
}