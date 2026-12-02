class Circle {
    private double radius;
    public Circle(double radius) { setRadius(radius); }
    public double getRadius() { return radius; }
    public void setRadius(double radius) {
        if (radius <= 0) throw new IllegalArgumentException("Radius must be positive.");
        this.radius = radius;
    }
    public double calculateArea() { return Math.PI * radius * radius; }
    public double calculatePerimeter() { return 2 * Math.PI * radius; }
}
public class Exercise05 {
    public static void main(String[] args) {
        Circle c = new Circle(5);
        System.out.println("Radius: " + c.getRadius());
        System.out.printf("Area: %.2f%nPerimeter: %.2f%n", c.calculateArea(), c.calculatePerimeter());
        c.setRadius(7);
        System.out.printf("Updated radius: %.1f, area: %.2f, perimeter: %.2f%n",
                c.getRadius(), c.calculateArea(), c.calculatePerimeter());
    }
}
