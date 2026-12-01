package behavioural_patterns.memento_pattern.graphic_editor_app;

public class GraphicEditor {
    private ShapeType shapeType;
    private String color;
    private int size;
    private int x;
    private int y;
    public void setShape(ShapeType shapeType, String color, int size, int x, int y){
        this.shapeType =shapeType;
        this.color = color;
        this.size =size;
        this.x = x;
        this.y = y;
    }
    public ShapeType getShapeType() {
        return shapeType;
    }

    public String getColor() {
        return color;
    }

    public int getSize() {
        return size;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public GraphicEditorMemento saveCurrentState(){
         return new GraphicEditorMemento(shapeType, color, size, x, y);
    }
    public void updateGraphicEditorState(GraphicEditorMemento editorMemento){
        shapeType = editorMemento.getShapeType();
        color = editorMemento.getColor();
        size = editorMemento.getSize();
        x = editorMemento.getX();
        y = editorMemento.getY();
    }
    public String getShape() {
        return "Shape: " + shapeType + ", Position: (" + x + ", " + y + "), Color: " + color + ", Size: " + size;
    }

}
