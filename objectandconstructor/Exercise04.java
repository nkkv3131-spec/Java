class Circle {
    private double radius;

    public Circle(double radius) { this.radius = radius; }
    public double getRadius() { return radius; }
    public void setRadius(double radius) { this.radius = radius; }
    public double area() { return Math.PI * radius * radius; }
    public double circumference() { return 2 * Math.PI * radius; }
}

public class Exercise04 {
    public static void main(String[] args) {
        Circle circle = new Circle(4);
        System.out.println("Radius: " + circle.getRadius());
        System.out.printf("Area: %.2f%n", circle.area());
        System.out.printf("Circumference: %.2f%n", circle.circumference());

        circle.setRadius(6);
        System.out.println("Updated radius: " + circle.getRadius());
    }
}
