package com.Dec13;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

// Custom Exception
class FlightNotFoundException extends Exception {
    public FlightNotFoundException(String message) {
        super(message);
    }
}

class DuplicateFlightException extends Exception {
    public DuplicateFlightException(String message) {
        super(message);
    }
}

class InvalidPriceException extends Exception {
    public InvalidPriceException(String message) {
        super(message);
    }
}

// Flight Class
class Flight {
    int flightId;
    String flightName;
    String source;
    String destination;
    double ticketPrice;

    Flight(int flightId, String flightName,String source, String destination,double ticketPrice) {

        this.flightId = flightId;
        this.flightName = flightName;
        this.source = source;
        this.destination = destination;
        this.ticketPrice = ticketPrice;
    }

    void display() {
        System.out.println("Flight ID: " + flightId);
        System.out.println("Flight Name: " + flightName);
        System.out.println("Source: " + source);
        System.out.println("Destination: " + destination);
        System.out.println("Ticket Price: " + ticketPrice);
        System.out.println("------------------------");
    }
}

// Main Class
public class FlightTicketBooking {

    // Map<K,V> K = Key, V = Value
    static HashMap<Integer, Flight> flights =
            new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    // Add Flight
    static void addFlight()
            throws DuplicateFlightException,InvalidPriceException {

        System.out.print("Enter Flight ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (flights.containsKey(id)) {
            throw new DuplicateFlightException("Flight ID already exists!");
        }

        System.out.print("Enter Flight Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Source: ");
        String source = sc.nextLine();

        System.out.print("Enter Destination: ");
        String destination = sc.nextLine();

        System.out.print("Enter Ticket Price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            throw new InvalidPriceException(
                    "Ticket price must be greater than zero!");
        }

        Flight f = new Flight(id, name, source,
                              destination, price);

        flights.put(id, f);

        System.out.println("Flight added successfully!");
    }

    // Display All Flights
    static void displayFlights() {

        if (flights.isEmpty()) {
            System.out.println("No flights available!");
            return;
        }

        for (Map.Entry<Integer, Flight> entry :
                flights.entrySet()) {

            entry.getValue().display();
        }
    }

    // Search Flight
    static void searchFlight()
            throws FlightNotFoundException {

        System.out.print("Enter Flight ID: ");
        int id = sc.nextInt();

        if (!flights.containsKey(id)) {
            throw new FlightNotFoundException(
                    "Flight not found!");
        }

        flights.get(id).display();
    }


    

// Update Flight
static void updateFlight()
        throws FlightNotFoundException,
               InvalidPriceException {

    System.out.print("Enter Flight ID: ");
    int id = sc.nextInt();
    sc.nextLine();

    if (!flights.containsKey(id)) {
        throw new FlightNotFoundException(
                "Flight not found!");
    }

    Flight f = flights.get(id);

    System.out.print("Enter New Flight Name: ");
    f.flightName = sc.nextLine();

    System.out.print("Enter New Source: ");
    f.source = sc.nextLine();

    System.out.print("Enter New Destination: ");
    f.destination = sc.nextLine();

    System.out.print("Enter New Ticket Price: ");
    double price = sc.nextDouble();

    if (price <= 0) {
        throw new InvalidPriceException(
                "Invalid ticket price!");
    }

    f.ticketPrice = price;

    System.out.println("Flight updated successfully!");
}

// Delete Flight
static void deleteFlight()
        throws FlightNotFoundException {

    System.out.print("Enter Flight ID: ");
    int id = sc.nextInt();

    if (!flights.containsKey(id)) {
        throw new FlightNotFoundException(
                "Flight not found!");
    }

    flights.remove(id);

    System.out.println("Flight deleted successfully!");
}

// Search Flight By Destination
static void searchByDestination() {

    sc.nextLine();

    System.out.print("Enter Destination: ");
    String destination = sc.nextLine();

    boolean found = false;

    for (Flight f : flights.values()) {

        if (f.destination.equalsIgnoreCase(destination)) {
            f.display();
            found = true;
        }
    }

    if (!found) {
        System.out.println(
                "No flights found for this destination!");
    }
}

// Main Method
public static void main(String[] args) {

    int choice = 0;

    do {
        try {

            System.out.println(
                "\n===== FLIGHT TICKET BOOKING SYSTEM ====="
            );

            System.out.println("1. Add Flight");
            System.out.println("2. Display All Flights");
            System.out.println("3. Search Flight");
            System.out.println("4. Update Flight");
            System.out.println("5. Delete Flight");
            System.out.println("6. Search By Destination");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addFlight();
                    break;

                case 2:
                    displayFlights();
                    break;

                case 3:
                    searchFlight();
                    break;

                case 4:
                    updateFlight();
                    break;

                case 5:
                    deleteFlight();
                    break;

                case 6:
                    searchByDestination();
                    break;

                case 7:
                    System.out.println(
                        "Thank you for using Flight Booking System!"
                    );
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } catch (FlightNotFoundException |
                 DuplicateFlightException |
                 InvalidPriceException e) {

            System.out.println("Error: " + e.getMessage());

        } catch (InputMismatchException e) {

            System.out.println(
                "Please enter valid input!"
            );

            sc.nextLine();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
            sc.nextLine();
        }

    } while (choice != 7);

    sc.close();
}
}