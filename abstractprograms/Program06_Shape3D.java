abstract class Shape3D {
    abstract double calculateVolume();
    abstract double calculateSurfaceArea();
}

class Sphere extends Shape3D {
    private final double radius;

    Sphere(double radius) {
        if (radius <= 0) throw new IllegalArgumentException("Radius must be positive.");
        this.radius = radius;
    }

    @Override
    double calculateVolume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }

    @Override
    double calculateSurfaceArea() {
        return 4 * Math.PI * radius * radius;
    }
}

class Cube extends Shape3D {
    private final double side;

    Cube(double side) {
        if (side <= 0) throw new IllegalArgumentException("Side must be positive.");
        this.side = side;
    }

    @Override
    double calculateVolume() {
        return Math.pow(side, 3);
    }

    @Override
    double calculateSurfaceArea() {
        return 6 * side * side;
    }
}

public class Program06_Shape3D {
    public static void main(String[] args) {
        Shape3D sphere = new Sphere(3);
        Shape3D cube = new Cube(4);

        System.out.printf("Sphere volume: %.2f%n", sphere.calculateVolume());
        System.out.printf("Sphere surface area: %.2f%n", sphere.calculateSurfaceArea());
        System.out.printf("Cube volume: %.2f%n", cube.calculateVolume());
        System.out.printf("Cube surface area: %.2f%n", cube.calculateSurfaceArea());
    }
}
