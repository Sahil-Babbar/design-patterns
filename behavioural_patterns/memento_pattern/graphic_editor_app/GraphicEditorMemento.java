package behavioural_patterns.memento_pattern.graphic_editor_app;

public class GraphicEditorMemento {
    private final ShapeType shapeType;
    private final String color;
    private final int size;
    private final int x;
    private final int y;

    public GraphicEditorMemento(ShapeType shapeType, String color, int size, int x, int y) {
        this.shapeType = shapeType;
        this.color = color;
        this.size = size;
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
}
