package behavioural_patterns.strategic_pattern;

public class HTMLTextFormatter implements TextFormatter{
    @Override
    public String format(String content) {
        return "<HTML><BODY>"+ content+"</BODY></HTML>";
    }
}
