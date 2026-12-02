package behavioural_patterns.strategic_pattern;

public class FormatTextMain {
    public static void main(String[] args) {
        Document document = new Document();
        document.setContent("SAHIL");
        document.setTextFormatter(new PlainTextFormatter());

        System.out.println("Plain text -"+ document.formatText());

        document.setTextFormatter(new HTMLTextFormatter());
        System.out.println("HTML text format "+ document.formatText());;

    }
}
