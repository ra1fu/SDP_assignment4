package bridge;

// Square.java
// Another Refined Abstraction. Represents a square shape.
// Cleanly separates shape logic from rendering implementation.
public final class Square extends Shape {
    private double left;  // X coordinate of the top-left corner.
    private double top;   // Y coordinate of the top-left corner.
    private double side;  // Side length of the square.

    // Constructor validates side and sets immutable geometry fields.
    public Square(Renderer renderer, double left, double top, double side) {
        super(renderer);
        if (side <= 0) throw new IllegalArgumentException("side must be > 0");
        this.left = left;
        this.top = top;
        this.side = side;
    }

    // Delegates drawing to the renderer. Abstraction knows 'what', renderer knows 'how'.
    @Override
    public void draw() {
        renderer.drawSquare(left, top, side);
    }

    // Provides simple scaling functionality with validation.
    public void resize(double factor) {
        if (factor <= 0) throw new IllegalArgumentException("factor must be > 0");
        side *= factor;
    }
}