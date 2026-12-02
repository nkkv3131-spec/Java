class Shape {
    double getArea() {
        return 0.0;
    }

    double getPerimeter() {
        return 0.0;
    }
}

class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}

class Rectangle extends Shape {
    private final double length;
    private final double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double getArea() {
        return length * width;
    }

    @Override
    double getPerimeter() {
        return 2 * (length + width);
    }
}

class Triangle extends Shape {
    private final double a;
    private final double b;
    private final double c;

    Triangle(double a, double b, double c) {
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("Invalid triangle sides.");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    double getArea() {
        double s = getPerimeter() / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c)); // Heron's formula
    }

    @Override
    double getPerimeter() {
        return a + b + c;
    }
}

public class Program06_ShapeAreaPerimeter {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(3),
            new Rectangle(4, 5),
            new Triangle(3, 4, 5)
        };

        for (Shape shape : shapes) {
            System.out.printf("%s - Area: %.2f, Perimeter: %.2f%n",
                shape.getClass().getSimpleName(),
                shape.getArea(), shape.getPerimeter());
        }
    }
}