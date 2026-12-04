abstract class GeometricShape {
    abstract double area();
    abstract double perimeter();
}

class Triangle extends GeometricShape {
    private final double a, b, c;

    Triangle(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0 ||
            a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("Invalid triangle sides.");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    double area() {
        double s = perimeter() / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    double perimeter() {
        return a + b + c;
    }
}

class Square extends GeometricShape {
    private final double side;

    Square(double side) {
        if (side <= 0) throw new IllegalArgumentException("Side must be positive.");
        this.side = side;
    }

    @Override
    double area() {
        return side * side;
    }

    @Override
    double perimeter() {
        return 4 * side;
    }
}

public class Program12_GeometricShapes {
    public static void main(String[] args) {
        GeometricShape triangle = new Triangle(3, 4, 5);
        GeometricShape square = new Square(4);

        System.out.printf("Triangle area: %.2f%n", triangle.area());
        System.out.printf("Triangle perimeter: %.2f%n", triangle.perimeter());
        System.out.printf("Square area: %.2f%n", square.area());
        System.out.printf("Square perimeter: %.2f%n", square.perimeter());
    }
}
