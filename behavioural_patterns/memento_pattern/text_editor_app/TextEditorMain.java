package behavioural_patterns.memento_pattern.text_editor_app;

public class TextEditorMain {
    public static void main(String[] args) {
        TextEditor textEditor = new TextEditor();
        Caretaker caretaker = new Caretaker();
        textEditor.write("Hello World");
        caretaker.saveState(textEditor);
        textEditor.write("Hello Sahil");
        caretaker.saveState(textEditor);
        textEditor.write("Hello everyone");
        caretaker.saveState(textEditor);
        caretaker.undo(textEditor);
        System.out.println(textEditor.getContent());
    }
}