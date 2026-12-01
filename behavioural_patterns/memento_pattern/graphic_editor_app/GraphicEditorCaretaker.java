package behavioural_patterns.memento_pattern.graphic_editor_app;

import java.util.Stack;

public class GraphicEditorCaretaker {
    Stack<GraphicEditorMemento>graphicEditorHistory = new Stack<>();

    public void save(GraphicEditor graphicEditor){
        graphicEditorHistory.push(graphicEditor.saveCurrentState());
    }
    public void undo(GraphicEditor graphicEditor){
        graphicEditorHistory.pop();
        graphicEditor.updateGraphicEditorState(graphicEditorHistory.peek());
    }
}
