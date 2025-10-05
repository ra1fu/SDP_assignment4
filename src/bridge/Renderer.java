package bridge;

// Renderer.java
// Interface representing the 'Implementor' in the Bridge pattern.
// Defines low-level drawing operations that concrete renderers must implement.
public interface Renderer {
    // Draw a circle using given coordinates and radius.
    void drawCircle(double centerX, double centerY, double radius);

    // Draw a square using top-left coordinates and side length.
    void drawSquare(double left, double top, double side);
}