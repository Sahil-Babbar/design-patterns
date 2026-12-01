package behavioural_patterns.memento_pattern.text_editor_app;

public class TextEditor {
    private String content;

    public void write(String text){
        this.content = text;
    }
    public String getContent() {
        return content;
    }

    // save the current state of editor
    public EditorMemento save(){
        return new EditorMemento(content);
    }

    //Restore (memento -> update the current state)
    public void restore(EditorMemento memento){
        content = memento.getContent();
    }
}