class Shape {
    void draw() {
        System.out.println("Drawing a shape.");
    }

    double calculateArea() {
        return 0.0;
    }
}

class Circle extends Shape {
    protected final double radius;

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

class Cylinder extends Shape {
    private final double radius;
    private final double height;

    Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    @Override
    void draw() {
        System.out.println("Drawing a cylinder.");
    }

    @Override
    double calculateArea() {
        // Total surface area = 2πr² + 2πrh
        return 2 * Math.PI * radius * radius
             + 2 * Math.PI * radius * height;
    }
}

public class Program12_CircleCylinder {
    public static void main(String[] args) {
        Shape circle = new Circle(3);
        Shape cylinder = new Cylinder(3, 5);

        circle.draw();
        System.out.printf("Circle area: %.2f%n", circle.calculateArea());

        cylinder.draw();
        System.out.printf("Cylinder total surface area: %.2f%n",
            cylinder.calculateArea());
    }
}