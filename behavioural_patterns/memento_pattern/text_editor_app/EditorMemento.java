package behavioural_patterns.memento_pattern.text_editor_app;

// this class is used to keep internal state of the textEditor content
public class EditorMemento {
    private final String content;

    public EditorMemento(String content) {
        this.content = content;
    }
    public String getContent() {
        return content;
    }
}