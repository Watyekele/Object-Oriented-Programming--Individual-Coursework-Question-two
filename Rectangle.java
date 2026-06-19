
public class Rectangle extends Shape {

    private double width;
    private double height;

    //  Constructor 
    public Rectangle(double width, double height) {
        super();
        if (width <= 0 || height <= 0) throw new InvalidShapeException(
            "Rectangle dimensions must be positive. Got: " + width + " x " + height);
        this.width  = width;
        this.height = height;
    }

    public Rectangle(double width, double height, String color, boolean filled) {
        super(color, filled);
        if (width <= 0 || height <= 0) throw new InvalidShapeException(
            "Rectangle dimensions must be positive. Got: " + width + " x " + height);
        this.width  = width;
        this.height = height;
    }

    //  Getters 
    public double getWidth()  { return width; }
    public double getHeight() { return height; }

    //  Abstract method implementations 
    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public void resize(double factor) {
        if (factor <= 0) throw new InvalidShapeException(
            "Resize factor must be positive. Got: " + factor);
        width  *= factor;
        height *= factor;
    }

    @Override
    public String toString() {
        return "Rectangle[width=" + String.format("%.2f", width) +
               ", height=" + String.format("%.2f", height) +
               ", " + super.toString() + "]";
    }
}
