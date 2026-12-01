abstract class Shape {
    public abstract double calculateArea();
    public abstract double calculatePerimeter();
}

class Rectangle extends Shape {
    private double width, height;
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    public double calculateArea() { return width * height; }
    public double calculatePerimeter() { return 2 * (width + height); }
}

class Circle extends Shape {
    private double radius;
    public Circle(double radius) { this.radius = radius; }
    public double calculateArea() { return Math.PI * radius * radius; }
    public double calculatePerimeter() { return 2 * Math.PI * radius; }
}

class Triangle extends Shape {
    private double a, b, c;
    public Triangle(double a, double b, double c) {
        if (a + b <= c || a + c <= b || b + c <= a)
            throw new IllegalArgumentException("Invalid triangle sides");
        this.a = a; this.b = b; this.c = c;
    }
    public double calculateArea() {
        double s = calculatePerimeter() / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
    public double calculatePerimeter() { return a + b + c; }
}

public class Exercise16 {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Rectangle(4, 5),
            new Circle(3),
            new Triangle(3, 4, 5)
        };
        for (Shape shape : shapes) {
            System.out.printf("%s: Area = %.2f, Perimeter = %.2f%n",
                    shape.getClass().getSimpleName(),
                    shape.calculateArea(), shape.calculatePerimeter());
        }
    }
}
