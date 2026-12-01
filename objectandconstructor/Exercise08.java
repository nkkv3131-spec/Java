class TrafficLight {
    private String color;
    private int durationSeconds;

    public TrafficLight(String color, int durationSeconds) {
        this.color = color;
        this.durationSeconds = durationSeconds;
    }

    public void changeColor(String newColor) { color = newColor; }
    public boolean isRed() { return color.equalsIgnoreCase("red"); }
    public boolean isGreen() { return color.equalsIgnoreCase("green"); }
    public void display() {
        System.out.println("Color: " + color + ", Duration: " + durationSeconds + " seconds");
    }
}

public class Exercise08 {
    public static void main(String[] args) {
        TrafficLight light = new TrafficLight("Red", 30);
        light.display();
        System.out.println("Is red? " + light.isRed());
        light.changeColor("Green");
        light.display();
        System.out.println("Is green? " + light.isGreen());
    }
}
