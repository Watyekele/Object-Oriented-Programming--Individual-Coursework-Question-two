
public class Triangle extends Shape {

    private double sideA;
    private double sideB;
    private double sideC;

    //  Constructor 
    public Triangle(double a, double b, double c) {
        super();
        validateSides(a, b, c);
        this.sideA = a;
        this.sideB = b;
        this.sideC = c;
    }

    public Triangle(double a, double b, double c, String color, boolean filled) {
        super(color, filled);
        validateSides(a, b, c);
        this.sideA = a;
        this.sideB = b;
        this.sideC = c;
    }

    //  Validation: sides must be positive AND satisfy triangle inequality 
    private void validateSides(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new InvalidShapeException(
                "All triangle sides must be positive. Got: " + a + ", " + b + ", " + c);
        }
        // Triangle inequality: sum of any two sides must exceed the third
        if ((a + b <= c) || (a + c <= b) || (b + c <= a)) {
            throw new InvalidShapeException(
                "Invalid triangle: sides " + a + ", " + b + ", " + c +
                " violate the triangle inequality.");
        }
    }

    //  Getters 
    public double getSideA() { return sideA; }
    public double getSideB() { return sideB; }
    public double getSideC() { return sideC; }

    //  Abstract method implementations 
    @Override
    public double getArea() {
        // Heron's formula: area = √(s(s-a)(s-b)(s-c))  where s = semi-perimeter
        double s = getPerimeter() / 2.0;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }

    @Override
    public double getPerimeter() {
        return sideA + sideB + sideC;
    }

    @Override
    public void resize(double factor) {
        if (factor <= 0) throw new InvalidShapeException(
            "Resize factor must be positive. Got: " + factor);
        sideA *= factor;
        sideB *= factor;
        sideC *= factor;
    }

    @Override
    public String toString() {
        return "Triangle[sides=" + String.format("%.2f", sideA) +
               "/" + String.format("%.2f", sideB) +
               "/" + String.format("%.2f", sideC) +
               ", " + super.toString() + "]";
    }
}
