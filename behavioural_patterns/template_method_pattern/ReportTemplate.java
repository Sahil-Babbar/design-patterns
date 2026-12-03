package behavioural_patterns.template_method_pattern;

public abstract class ReportTemplate {
    public final void generateReport(){
        gatherData();
        processData();
        formatData();
    }
    public abstract void gatherData();
    public abstract void processData();
    public abstract void formatData();
    public void print(){
        System.out.println("final report-");
    }
}
