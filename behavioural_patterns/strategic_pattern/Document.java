package behavioural_patterns.strategic_pattern;


public class Document {
    private String content;
    private TextFormatter textFormatter;

    public void setContent(String content) {
        this.content = content;
    }

    public void setTextFormatter(TextFormatter textFormatter) {
        this.textFormatter = textFormatter;
    }

    public String formatText(){
        return textFormatter.format(content);
    }
}
