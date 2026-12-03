package behavioural_patterns.template_method_pattern;

import java.util.Scanner;

public class SalesReport extends ReportTemplate{
    private Scanner sc;

    public SalesReport(Scanner sc) {
        this.sc = sc;
    }

    @Override
    public void gatherData() {
        String data = sc.nextLine();
        System.out.println("gathered data for Sales" + data);
    }

    @Override
    public void processData() {
        System.out.println("processing data for sales");
    }

    @Override
    public void formatData() {
        System.out.println("formatting data for sales");
    }
}
