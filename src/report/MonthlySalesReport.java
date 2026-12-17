
package report;

public class MonthlySalesReport extends Report {

    private int month;
    private int year;
    private int totalOrders;
    private double totalRevenue;

    public MonthlySalesReport(int month, int year,
                              int totalOrders, double totalRevenue) {

        super("Monthly Sales Report");

        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Invalid month!");
        }

        this.month = month;
        this.year = year;
        this.totalOrders = totalOrders;
        this.totalRevenue = totalRevenue;
    }

    @Override
    public void generateReport() {
        displayReportInfo();

        System.out.println("Month: " + month);
        System.out.println("Year: " + year);
        System.out.println("Total Orders: " + totalOrders);
        System.out.println("Monthly Revenue: " + totalRevenue);
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }
}
