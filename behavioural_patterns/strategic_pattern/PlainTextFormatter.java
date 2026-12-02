package behavioural_patterns.strategic_pattern;

public class PlainTextFormatter implements TextFormatter{
    @Override
    public String format(String content) {
        return content;
    }
}
