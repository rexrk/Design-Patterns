package Structural.ProxyPattern;

public class ReportServiceProxy implements ReportService {
    private final ReportService reportService;
    public ReportServiceProxy(FinancialReportService reportService) {
        this.reportService = reportService;
    }

    @Override
    public String generateReport(String userRole) {
        if(!"ADMIN".equalsIgnoreCase(userRole)){
            return "Access Denied";
        }

        System.out.println("Access granted. Logging report access.");
        return reportService.generateReport(userRole);
    }
}
