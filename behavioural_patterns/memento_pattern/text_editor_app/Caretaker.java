package behavioural_patterns.memento_pattern.text_editor_app;

import java.util.Stack;

// used for storing history(snapshopts of content)
public class Caretaker{
    private final Stack<EditorMemento> history = new Stack();

    public void saveState(TextEditor editor){
        history.push(editor.save());
    }
    public void undo(TextEditor editor){
        history.pop();
        editor.restore(history.peek());
    }
}