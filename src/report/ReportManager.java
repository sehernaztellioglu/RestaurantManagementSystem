
package report;

import java.util.ArrayList;
import java.util.List;

public class ReportManager {

    private List<Report> reports;

    public ReportManager() {
        reports = new ArrayList<>();
    }

    public void addReport(Report report) {
        if (report == null) {
            throw new IllegalArgumentException("Report cannot be null!");
        }

        reports.add(report);
    }

    public void generateAllReports() {
        if (reports.isEmpty()) {
            System.out.println("No reports available.");
            return;
        }

        for (Report report : reports) {
            System.out.println("\n-------------------------");
            report.generateReport();
        }
    }

    public void displayReportNames() {
        for (Report report : reports) {
            System.out.println(report.getReportName());
        }
    }

    public int getReportCount() {
        return reports.size();
    }
}

