package behavioural_patterns.template_method_pattern;

import java.util.Scanner;

public class InventoryReport extends ReportTemplate{
    private Scanner sc;

    public InventoryReport(Scanner sc) {
        this.sc = sc;
    }

    @Override
    public void gatherData() {
        String data = sc.nextLine();
        System.out.println("gathered data for inventory" + data);
    }

    @Override
    public void processData() {
        System.out.println("processing data for inventory");
    }

    @Override
    public void formatData() {
        System.out.println("formatting data for inventory");
    }
}
