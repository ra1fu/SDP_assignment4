package bridge;

// Circle.java
// Refined Abstraction extending Shape.
// Encapsulates circle-specific geometry and delegates rendering to the Renderer.
public final class Circle extends Shape {
    private double x;  // X coordinate of the circle's center.
    private double y;  // Y coordinate of the circle's center.
    private double radius; // Circle radius.

    // Constructor enforces valid radius and dependency injection for renderer.
    public Circle(Renderer renderer, double x, double y, double radius) {
        super(renderer);
        if (radius <= 0) throw new IllegalArgumentException("radius must be > 0");
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    // Delegates the drawing operation to the renderer.
    @Override
    public void draw() {
        renderer.drawCircle(x, y, radius);
    }

    // Resize operation demonstrating extendability of abstraction layer.
    public void resize(double factor) {
        if (factor <= 0) throw new IllegalArgumentException("factor must be > 0");
        radius *= factor;
    }
}