
public class Circle extends Shape {

    private double radius;

    //  Constructor 
    public Circle(double radius) {
        super(); // call Shape's default constructor
        if (radius <= 0) {
            // Throw our custom exception for invalid input
            throw new InvalidShapeException(
                "Circle radius must be positive. Got: " + radius);
        }
        this.radius = radius;
    }

    public Circle(double radius, String color, boolean filled) {
        super(color, filled);
        if (radius <= 0) throw new InvalidShapeException(
            "Circle radius must be positive. Got: " + radius);
        this.radius = radius;
    }

    //  Getter 
    public double getRadius() { return radius; }

    // Abstract method implementations 
    @Override
    public double getArea() {
        return Math.PI * radius * radius; // π × r²
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius; // 2πr (circumference)
    }

    @Override
    public void resize(double factor) {
        if (factor <= 0) throw new InvalidShapeException(
            "Resize factor must be positive. Got: " + factor);
        radius *= factor; // scale the radius
    }

    //  toString: override to add Circle-specific detail 
    @Override
    public String toString() {
        return "Circle[radius=" + String.format("%.2f", radius) +
               ", " + super.toString() + "]";
    }
}
