package behavioural_patterns.strategic_pattern;

public class MarkDownFormatting implements TextFormatter{
    @Override
    public String format(String content) {
        return "**" + content +"**";
    }
}
