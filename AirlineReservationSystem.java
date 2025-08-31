import java.util.*;

class Flight {
    String flightNo, source, destination;
    int seats;

    Flight(String flightNo, String source, String destination, int seats) {
        this.flightNo = flightNo;
        this.source = source;
        this.destination = destination;
        this.seats = seats;
    }

    @Override
    public String toString() {
        return flightNo + " | " + source + " -> " + destination + " | Available Seats: " + seats;
    }
}

class Reservation {
    String passengerName;
    Flight flight;
    int seatsBooked;

    Reservation(String passengerName, Flight flight, int seatsBooked) {
        this.passengerName = passengerName;
        this.flight = flight;
        this.seatsBooked = seatsBooked;
    }

    @Override
    public String toString() {
        return "Passenger: " + passengerName + " | Flight: " + flight.flightNo +
                " | Route: " + flight.source + " -> " + flight.destination +
                " | Seats Booked: " + seatsBooked;
    }
}

public class AirlineReservationSystem {
    static Scanner sc = new Scanner(System.in);
    static List<Flight> flights = new ArrayList<>();
    static List<Reservation> reservations = new ArrayList<>();

    public static void main(String[] args) {
        // Sample flights
        flights.add(new Flight("AI101", "Delhi", "Mumbai", 50));
        flights.add(new Flight("AI102", "Mumbai", "Bangalore", 40));
        flights.add(new Flight("AI103", "Delhi", "Bangalore", 60));

        while (true) {
            System.out.println("\n=== Airline Reservation System ===");
            System.out.println("1. View All Flights");
            System.out.println("2. Search Flights");
            System.out.println("3. Book Ticket");
            System.out.println("4. View Reservations");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt(); sc.nextLine();

            switch (ch) {
                case 1 -> viewAllFlights();
                case 2 -> searchFlights();
                case 3 -> bookTicket();
                case 4 -> viewReservations();
                case 5 -> {
                    System.out.println("Thank you for using Airlines Reservation System!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void viewAllFlights() {
        System.out.println("\nAvailable Flights:");
        for (Flight f : flights) {
            System.out.println(f);
        }
    }

    static void searchFlights() {
        System.out.print("Enter Source: ");
        String src = sc.nextLine();
        System.out.print("Enter Destination: ");
        String dest = sc.nextLine();

        boolean found = false;
        for (Flight f : flights) {
            if (f.source.equalsIgnoreCase(src) && f.destination.equalsIgnoreCase(dest)) {
                System.out.println("Found: " + f);
                found = true;
            }
        }
        if (!found) System.out.println("No flights found!");
    }

    static void bookTicket() {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter Flight No: ");
        String fno = sc.nextLine();

        Flight selected = null;
        for (Flight f : flights) {
            if (f.flightNo.equalsIgnoreCase(fno)) {
                selected = f;
                break;
            }
        }

        if (selected == null) {
            System.out.println("Flight not found!");
            return;
        }

        System.out.print("Enter number of seats: ");
        int n = sc.nextInt(); sc.nextLine();

        if (n <= 0 || n > selected.seats) {
            System.out.println("Invalid number of seats!");
            return;
        }

        selected.seats -= n;
        reservations.add(new Reservation(name, selected, n));
        System.out.println("Booking successful!");
    }

    static void viewReservations() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations yet.");
            return;
        }
        System.out.println("\nYour Reservations:");
        for (Reservation r : reservations) {
            System.out.println(r);
        }
    }
}