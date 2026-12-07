
package report;

import java.io.FileWriter;
import java.io.IOException;

public class ReportExporter {

    public void exportReport(Report report, String fileName) {

        if (report == null || fileName == null) {
            throw new IllegalArgumentException("Invalid report data!");
        }

        try (FileWriter writer = new FileWriter(fileName)) {

            writer.write("RESTAURANT MANAGEMENT SYSTEM\n");
            writer.write("============================\n");

            writer.write("Report Name: " + report.getReportName() + "\n");
            writer.write("Creation Date: " + report.getCreationDate() + "\n");

            writer.write("\nReport Details:\n");

            if (report instanceof DailySalesReport) {

                DailySalesReport daily = (DailySalesReport) report;

                writer.write("Total Orders: " + daily.getTotalOrders() + "\n");
                writer.write("Total Revenue: " + daily.getTotalRevenue() + "\n");

            } else if (report instanceof MonthlySalesReport) {

                MonthlySalesReport monthly = (MonthlySalesReport) report;

                writer.write("Monthly Revenue: " + monthly.getTotalRevenue() + "\n");

            } else if (report instanceof PaymentReport) {

                PaymentReport payment = (PaymentReport) report;

                writer.write("Total Payments: " + payment.getTotalPayments() + "\n");
            }

            System.out.println("Report exported successfully!");

        } catch (IOException e) {

            System.out.println("Error exporting report: " + e.getMessage());
        }
    }
}

