
public class ShapeDemo {

    //  printAreas: uses superclass reference → DYNAMIC BINDING 
    // The Shape[] can hold Circle, Rectangle, or Triangle objects.
    // Calling shape.getArea() calls the RIGHT version at runtime.
    public static void printAreas(Shape[] shapes) {
        System.out.println("\n--- Areas of all shapes ---");
        for (Shape shape : shapes) {
            // Dynamic binding: Java calls the correct getArea() at runtime
            System.out.printf("  %s  →  area = %.2f%n",
                shape.getClass().getSimpleName(), shape.getArea());
        }
    }

    // largest: finds the shape with the biggest area 
    public static Shape largest(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) return null;
        Shape biggest = shapes[0];
        for (Shape s : shapes) {
            if (s.getArea() > biggest.getArea()) {
                biggest = s;
            }
        }
        return biggest;
    }

    //  main 
    public static void main(String[] args) {

        // 1. Create valid shapes
        System.out.println(">>> Creating shapes:");
        Circle    c = new Circle(5.0, "red", true);
        Rectangle r = new Rectangle(4.0, 6.0, "blue", false);
        Triangle  t = new Triangle(3.0, 4.0, 5.0, "green", true); // right triangle

        System.out.println("  " + c);
        System.out.println("  " + r);
        System.out.println("  " + t);

        // 2. Store in Shape[] — this is the superclass reference (polymorphism)
        Shape[] shapes = { c, r, t };

        // 3. Print areas through dynamic binding
        printAreas(shapes);
        // OUTPUT LINE used for Q2(e):
        // "Circle → area = 78.54"  — Java called Circle.getArea(), not Shape.getArea()
        // because there IS no Shape.getArea() (abstract). This is dynamic binding.

        // 4. Find and print the largest shape
        Shape big = largest(shapes);
        System.out.println("\n--- Largest shape ---");
        System.out.println("  " + big);

        // 5. Resize demo
        System.out.println("\n>>> Resizing circle by factor 2:");
        c.resize(2.0);
        System.out.println("  After resize: " + c);

        // 6. Demonstrate catching InvalidShapeException
        System.out.println("\n>>> Attempting to create an INVALID triangle (1, 2, 100):");
        try {
            Triangle bad = new Triangle(1, 2, 100); // violates triangle inequality
            System.out.println("  Created (this should not print): " + bad);
        } catch (InvalidShapeException e) {
            // We catch our custom exception here
            System.out.println("  [!] Caught InvalidShapeException: " + e.getMessage());
        }

        // 7. Invalid resize
        System.out.println("\n>>> Attempting resize with negative factor:");
        try {
            r.resize(-3);
        } catch (InvalidShapeException e) {
            System.out.println("  [!] Caught InvalidShapeException: " + e.getMessage());
        }

        // 8. Re-print all areas after resize
        printAreas(shapes);
    }
}
