
package report;

import java.time.LocalDate;

public class DailySalesReport extends Report {

    private LocalDate reportDate;
    private int totalOrders;
    private double totalRevenue;

    public DailySalesReport(LocalDate reportDate,
                            int totalOrders,
                            double totalRevenue) {

        super("Daily Sales Report");
        this.reportDate = reportDate;
        this.totalOrders = totalOrders;
        this.totalRevenue = totalRevenue;
    }

    @Override
    public void generateReport() {
        displayReportInfo();

        System.out.println("Date: " + reportDate);
        System.out.println("Total Orders: " + totalOrders);
        System.out.println("Total Revenue: " + totalRevenue);
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public int getTotalOrders() {
        return totalOrders;
    }
}

