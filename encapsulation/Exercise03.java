class Rectangle {
    private double length, width;
    public Rectangle(double length, double width) { setLength(length); setWidth(width); }
    public double getLength() { return length; }
    public void setLength(double length) {
        if (length <= 0) throw new IllegalArgumentException("Length must be positive.");
        this.length = length;
    }
    public double getWidth() { return width; }
    public void setWidth(double width) {
        if (width <= 0) throw new IllegalArgumentException("Width must be positive.");
        this.width = width;
    }
}
public class Exercise03 {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(10, 5);
        System.out.println("Length: " + r.getLength() + ", Width: " + r.getWidth());
        r.setLength(12); r.setWidth(6);
        System.out.println("Updated length: " + r.getLength() + ", width: " + r.getWidth());
    }
}
