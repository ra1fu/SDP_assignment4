package bridge;

// App.java
// Client code demonstrating Bridge usage.
// Follows Open/Closed Principle: we can add new Shapes or Renderers without modifying existing code.
public class App {
    public static void main(String[] args) {
        // Create renderers (implementations).
        Renderer vector = new VectorRenderer();
        Renderer raster = new RasterRenderer();

        // Create shapes with injected renderers.
        Shape circle = new Circle(vector, 50, 40, 10);
        Shape square = new Square(raster, 10, 10, 20);

        // Draw shapes using respective rendering strategies.
        circle.draw();  // Expected output: vector-style circle drawing.
        square.draw();  // Expected output: raster-style square drawing.

        // Demonstrate dynamic flexibility — same shape, different renderer.
        Shape circleOnRaster = new Circle(raster, 0, 0, 5);
        circleOnRaster.draw();  // Now rendered as raster, not vector.
    }
}