class Shape {
    double getPerimeter() {
        return 0.0;
    }

    double getArea() {
        return 0.0;
    }
}

class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Radius cannot be negative.");
        }
        this.radius = radius;
    }

    @Override
    double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    double getArea() {
        return Math.PI * radius * radius;
    }
}

public class Program08_ShapeCircle {
    public static void main(String[] args) {
        Circle circle = new Circle(5);

        System.out.printf("Circle area: %.2f%n", circle.getArea());
        System.out.printf("Circle perimeter: %.2f%n", circle.getPerimeter());
    }
}