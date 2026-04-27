package com.interviewprep.patterns.structural.proxy;

public class ProxyExample {
    public static void main(String[] args) {
        ReportService service = new SecureReportProxy(new RealReportService(), "ADMIN");
        service.generateReport();
    }
}

interface ReportService { void generateReport(); }
class RealReportService implements ReportService { public void generateReport(){ System.out.println("Sensitive report generated"); } }
class SecureReportProxy implements ReportService {
    private final ReportService target;
    private final String role;
    SecureReportProxy(ReportService target, String role){ this.target = target; this.role = role; }
    public void generateReport() {
        if (!"ADMIN".equals(role)) throw new SecurityException("Access denied");
        target.generateReport();
    }
}
