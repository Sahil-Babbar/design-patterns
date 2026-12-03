package behavioural_patterns.template_method_pattern;

import java.util.Scanner;

public class ReportGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ReportTemplate employeeReport = new EmployeeReport(sc);
        System.out.println("generating employee report");
        employeeReport.generateReport();

        ReportTemplate salesReport = new SalesReport(sc);
        System.out.println("generating sales report");
        salesReport.generateReport();

        ReportTemplate inventoryReport = new InventoryReport(sc);
        System.out.println("generating inventory report");
        inventoryReport.generateReport();
    }
}
