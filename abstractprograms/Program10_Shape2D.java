abstract class Shape2D {
    abstract void draw();
    abstract void resize(double factor);
}

class Rectangle extends Shape2D {
    private double width;
    private double height;

    Rectangle(double width, double height) {
        if (width <= 0 || height <= 0) throw new IllegalArgumentException("Dimensions must be positive.");
        this.width = width;
        this.height = height;
    }

    @Override
    void draw() {
        System.out.println("Drawing a rectangle.");
    }

    @Override
    void resize(double factor) {
        if (factor <= 0) throw new IllegalArgumentException("Resize factor must be positive.");
        width *= factor;
        height *= factor;
        System.out.printf("Rectangle resized: width = %.2f, height = %.2f%n", width, height);
    }
}

class Circle extends Shape2D {
    private double radius;

    Circle(double radius) {
        if (radius <= 0) throw new IllegalArgumentException("Radius must be positive.");
        this.radius = radius;
    }

    @Override
    void draw() {
        System.out.println("Drawing a circle.");
    }

    @Override
    void resize(double factor) {
        if (factor <= 0) throw new IllegalArgumentException("Resize factor must be positive.");
        radius *= factor;
        System.out.printf("Circle resized: radius = %.2f%n", radius);
    }
}

public class Program10_Shape2D {
    public static void main(String[] args) {
        Shape2D rectangle = new Rectangle(4, 6);
        Shape2D circle = new Circle(3);

        rectangle.draw();
        rectangle.resize(2);

        circle.draw();
        circle.resize(1.5);
    }
}
