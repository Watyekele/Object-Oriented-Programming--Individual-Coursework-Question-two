
public abstract class Shape {

    // Protected: subclasses can access directly; outside classes cannot
    protected String  color  = "white";
    protected boolean filled = false;

    //  Constructor 1: default (uses field defaults above) 
    public Shape() { }

    //  Constructor 2: with color and fill 
    public Shape(String color, boolean filled) {
        this.color  = color;
        this.filled = filled;
    }

    //  ABSTRACT methods — every subclass MUST provide its own version 
    public abstract double getArea();
    public abstract double getPerimeter();
    public abstract void   resize(double factor); // scales all dimensions by factor

    //  Getters / Setters 
    public String  getColor()           { return color; }
    public boolean isFilled()           { return filled; }
    public void    setColor(String c)   { this.color = c; }
    public void    setFilled(boolean f) { this.filled = f; }

    //  Concrete toString (all shapes share this format) 
    @Override
    public String toString() {
        return "Shape[color=" + color +
               ", filled=" + filled +
               ", area=" + String.format("%.2f", getArea()) +
               ", perimeter=" + String.format("%.2f", getPerimeter()) + "]";
    }
}
