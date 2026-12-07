
package report;

import java.time.LocalDate;

public abstract class Report {

    private String reportName;
    private LocalDate creationDate;

    public Report(String reportName) {
        this.reportName = reportName;
        this.creationDate = LocalDate.now();
    }

    public String getReportName() {
        return reportName;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public abstract void generateReport();

    public void displayReportInfo() {
        System.out.println("Report: " + reportName);
        System.out.println("Created: " + creationDate);
    }
}

