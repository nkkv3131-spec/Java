class Shape {
    void draw() {
        System.out.println("Drawing a shape.");
    }

    double calculateArea() {
        return 0.0;
    }
}

class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    void draw() {
        System.out.println("Drawing a circle: ○");
    }

    @Override
    double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Square extends Shape {
    private final double side;

    Square(double side) {
        this.side = side;
    }

    @Override
    void draw() {
        System.out.println("Drawing a square: □");
    }

    @Override
    double calculateArea() {
        return side * side;
    }
}

class Triangle extends Shape {
    private final double base;
    private final double height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    void draw() {
        System.out.println("Drawing a triangle: △");
    }

    @Override
    double calculateArea() {
        return 0.5 * base * height;
    }
}

public class Program08_ShapeDrawArea {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(3),
            new Square(4),
            new Triangle(5, 6)
        };

        for (Shape shape : shapes) {
            shape.draw();
            System.out.printf("Area: %.2f%n", shape.calculateArea());
        }
    }
}