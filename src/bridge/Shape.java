package bridge;

// Shape.java
// Abstract class representing the 'Abstraction' part of the Bridge.
// Maintains a reference to a Renderer and defines the high-level drawing API.
import java.util.Objects;

public abstract class Shape {
    // Composition link to the 'Implementor' — the Renderer.
    protected final Renderer renderer;

    // Constructor uses dependency injection to ensure flexibility and testability.
    protected Shape(Renderer renderer) {
        // Null-check ensures fail-fast behavior for invalid dependencies.
        this.renderer = Objects.requireNonNull(renderer, "renderer");
    }

    // Abstract draw() method to be implemented by specific shapes.
    public abstract void draw();
}