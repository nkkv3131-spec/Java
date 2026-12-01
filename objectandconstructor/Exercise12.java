import java.time.LocalDateTime;

class Airplane {
    private String flightNumber;
    private String destination;
    private LocalDateTime departureTime;
    private boolean delayed;

    public Airplane(String flightNumber, String destination, LocalDateTime departureTime) {
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.departureTime = departureTime;
        this.delayed = false;
    }
    public void delay(int minutes) {
        if (minutes > 0) {
            departureTime = departureTime.plusMinutes(minutes);
            delayed = true;
        }
    }
    public String flightStatus() { return delayed ? "Delayed" : "On time"; }
    public void display() {
        System.out.println(flightNumber + " to " + destination + " | Departure: "
                + departureTime + " | Status: " + flightStatus());
    }
}

public class Exercise12 {
    public static void main(String[] args) {
        Airplane flight = new Airplane("AI202", "Delhi", LocalDateTime.of(2026, 12, 1, 10, 30));
        flight.display();
        flight.delay(45);
        flight.display();
    }
}
