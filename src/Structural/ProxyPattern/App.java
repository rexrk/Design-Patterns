package Structural.ProxyPattern;

public class App {
    public static void main(String[] args) {
        ReportService reportService =
                new ReportServiceProxy(new FinancialReportService());

        System.out.println(reportService.generateReport("USER"));
        System.out.println(reportService.generateReport("ADMIN"));
    }
}
