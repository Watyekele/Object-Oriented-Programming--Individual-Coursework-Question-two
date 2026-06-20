# Java OOP Coursework

This repository contains the Java source code for an object-oriented programming exercise a **Shape Hierarchy** (Question 2).

## Repository Structure

```
java-oop-coursework/
└── shapes/
    ├── Shape.java
    ├── Circle.java
    ├── Rectangle.java
    ├── Triangle.java
    ├── InvalidShapeException.java
    └── ShapeDemo.java
```

---

## Question 2 — Shape Hierarchy

A drawing-package style class hierarchy demonstrating inheritance, abstraction, polymorphism, and custom exceptions.

**Classes:**
- `Shape` — abstract base class with `getArea()`, `getPerimeter()`, `resize()`
- `Circle`, `Rectangle`, `Triangle` — concrete subclasses, each with their own area/perimeter formulas
- `InvalidShapeException` — custom unchecked exception thrown on invalid dimensions
- `ShapeDemo` — runnable demo class showing dynamic binding, the largest-shape search, and exception handling

**Key design notes:**
- `Shape` is abstract because a generic "shape" has no meaningful area or perimeter — every subclass must supply its own formula.
- `InvalidShapeException` extends `RuntimeException` (unchecked), since invalid dimensions are treated as programming errors rather than recoverable conditions.
- `printAreas(Shape[] shapes)` demonstrates dynamic binding: the same line of code calls a different `getArea()` implementation depending on the actual runtime type of each shape.

**To compile and run:**
```bash
cd shapes
javac *.java
java ShapeDemo
```

---

## Requirements

- Java SE 8 or later (JDK required to compile, not just JRE)
- No external dependencies — pure Java, console-based

## Author
WATYEKELE HAWALI NALUUME VU-BSF-2507-0363-EVE
