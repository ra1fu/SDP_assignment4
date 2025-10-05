package bridge;

// VectorRenderer.java
// Concrete implementation of Renderer that simulates vector-based drawing.
// Follows SRP (Single Responsibility Principle): only responsible for vector rendering.
public final class VectorRenderer implements Renderer {

    @Override
    public void drawCircle(double x, double y, double r) {
        // Use formatted output for clarity and consistent numeric precision.
        System.out.printf("[Vector] circle cx=%.2f cy=%.2f r=%.2f%n", x, y, r);
    }

    @Override
    public void drawSquare(double left, double top, double side) {
        System.out.printf("[Vector] square left=%.2f top=%.2f side=%.2f%n", left, top, side);
    }
}
