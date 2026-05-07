package Structural.ProxyPattern;

public class FinancialReportService implements ReportService {
    @Override
    public String generateReport(String userRole) {
        return "Sensitive financial report generated";
    }
}
