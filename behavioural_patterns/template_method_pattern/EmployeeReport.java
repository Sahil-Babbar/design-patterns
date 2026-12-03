package behavioural_patterns.template_method_pattern;

import java.util.Scanner;

public class EmployeeReport extends ReportTemplate{
    private Scanner sc;

    public EmployeeReport(Scanner sc) {
        this.sc = sc;
    }

    @Override
    public void gatherData() {
        String data = sc.nextLine();
        System.out.println("gathered data for employee " + data);
    }

    @Override
    public void processData() {
        System.out.println("processing data for employee report");
    }

    @Override
    public void formatData() {
        System.out.println("formatting data for employee report");
    }
}
