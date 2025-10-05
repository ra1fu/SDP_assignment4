package bridge;

// RasterRenderer.java
// Concrete implementation of Renderer that simulates raster-based drawing.
// This class could later evolve to handle pixel-based output.
public final class RasterRenderer implements Renderer {

    @Override
    public void drawCircle(double x, double y, double r) {
        // Clear, descriptive message showing rendering type and parameters.
        System.out.printf("[Raster] circle cx=%.2f cy=%.2f r=%.2f%n", x, y, r);
    }

    @Override
    public void drawSquare(double left, double top, double side) {
        System.out.printf("[Raster] square left=%.2f top=%.2f side=%.2f%n", left, top, side);
    }
}