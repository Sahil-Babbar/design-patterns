package behavioural_patterns.memento_pattern.graphic_editor_app;

import static behavioural_patterns.memento_pattern.graphic_editor_app.ShapeType.RECTANGLE;
import static behavioural_patterns.memento_pattern.graphic_editor_app.ShapeType.SQUARE;

public class GraphicEditorMain {
    public static void main(String[] args) {
        GraphicEditor graphicEditor = new GraphicEditor();
        GraphicEditorCaretaker caretaker = new GraphicEditorCaretaker();
        graphicEditor.setShape(SQUARE,"RED",10, 4,4);
        caretaker.save(graphicEditor);
        graphicEditor.setShape(RECTANGLE, "RED", 20, 5, 4 );
        caretaker.save(graphicEditor);
        caretaker.undo(graphicEditor);
        System.out.println(graphicEditor.getShape());

    }
}
