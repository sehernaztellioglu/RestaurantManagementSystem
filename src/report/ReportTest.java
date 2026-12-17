
package report;

import java.time.LocalDate;

public class ReportTest {

    public static void main(String[] args) {

        // Create Report Manager
        ReportManager manager = new ReportManager();

        // Create Daily Report
        DailySalesReport daily = new DailySalesReport(
                LocalDate.now(), 25, 12500
        );

        // Create Monthly Report
        MonthlySalesReport monthly = new MonthlySalesReport(
                12, 2026, 450, 185000
        );

        // Create Payment Report
        PaymentReport payment = new PaymentReport(
                5000, 7500
        );

        // Add reports
        manager.addReport(daily);
        manager.addReport(monthly);
        manager.addReport(payment);

        // Display all reports
        manager.generateAllReports();

        System.out.println("\nTotal Reports: " +
                manager.getReportCount());

        // Export Daily Report
        ReportExporter exporter = new ReportExporter();

        exporter.exportReport(daily, "daily_report.txt");
    }
}

