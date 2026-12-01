import java.util.ArrayList;
import java.util.List;

class Reservation {
    private String type;
    private String details;
    private int reservationId;

    public Reservation(String type, String details, int reservationId) {
        this.type = type;
        this.details = details;
        this.reservationId = reservationId;
    }
    public int getReservationId() { return reservationId; }
    public String toString() { return reservationId + " | " + type + " | " + details; }
}

class TravelBookingSystem {
    private List<String> flights = new ArrayList<String>();
    private List<String> hotels = new ArrayList<String>();
    private List<Reservation> reservations = new ArrayList<Reservation>();
    private int nextId = 1;

    public void addFlight(String flight) { flights.add(flight); }
    public void addHotel(String hotel) { hotels.add(hotel); }

    public void searchFlights(String destination) {
        System.out.println("Matching flights:");
        for (String flight : flights)
            if (flight.toLowerCase().contains(destination.toLowerCase()))
                System.out.println(flight);
    }
    public void searchHotels(String location) {
        System.out.println("Matching hotels:");
        for (String hotel : hotels)
            if (hotel.toLowerCase().contains(location.toLowerCase()))
                System.out.println(hotel);
    }
    public int bookFlight(String flightDetails) {
        Reservation r = new Reservation("Flight", flightDetails, nextId++);
        reservations.add(r);
        return r.getReservationId();
    }
    public int bookHotel(String hotelDetails) {
        Reservation r = new Reservation("Hotel", hotelDetails, nextId++);
        reservations.add(r);
        return r.getReservationId();
    }
    public boolean cancelReservation(int id) {
        return reservations.removeIf(r -> r.getReservationId() == id);
    }
    public void showReservations() {
        for (Reservation reservation : reservations) System.out.println(reservation);
    }
}

public class Exercise19 {
    public static void main(String[] args) {
        TravelBookingSystem system = new TravelBookingSystem();
        system.addFlight("Flight AB123 to Mumbai");
        system.addFlight("Flight CD456 to Delhi");
        system.addHotel("Sunrise Hotel - Mumbai");
        system.addHotel("City Inn - Delhi");

        system.searchFlights("Mumbai");
        system.searchHotels("Delhi");

        int flightBooking = system.bookFlight("Flight AB123 to Mumbai");
        system.bookHotel("Sunrise Hotel - Mumbai");
        System.out.println("Reservations:");
        system.showReservations();

        system.cancelReservation(flightBooking);
        System.out.println("After cancellation:");
        system.showReservations();
    }
}
