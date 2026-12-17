Code:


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


Output:
===== FLIGHT TICKET BOOKING SYSTEM =====
1. Add Flight
2. Display All Flights
3. Search Flight
4. Update Flight
5. Delete Flight
6. Search By Destination
7. Exit
Enter Choice: 1
Enter Flight ID: 101
Enter Flight Name: Indigo
Enter Source: Mumbai
Enter Destination: Delhi
Enter Ticket Price: 6800
Flight added successfully!

===== FLIGHT TICKET BOOKING SYSTEM =====
1. Add Flight
2. Display All Flights
3. Search Flight
4. Update Flight
5. Delete Flight
6. Search By Destination
7. Exit
Enter Choice: 1
Enter Flight ID: 201
Enter Flight Name: AirIndia
Enter Source: Delhi
Enter Destination: pune
Enter Ticket Price: 8600
Flight added successfully!

===== FLIGHT TICKET BOOKING SYSTEM =====
1. Add Flight
2. Display All Flights
3. Search Flight
4. Update Flight
5. Delete Flight
6. Search By Destination
7. Exit
Enter Choice: 1
Enter Flight ID: 105
Enter Flight Name: Alliance Air
Enter Source: Delhi
Enter Destination: Hyderabad
Enter Ticket Price: 9700
Flight added successfully!

===== FLIGHT TICKET BOOKING SYSTEM =====
1. Add Flight
2. Display All Flights
3. Search Flight
4. Update Flight
5. Delete Flight
6. Search By Destination
7. Exit
Enter Choice: 2
Flight ID: 101
Flight Name: Indigo
Source: Mumbai
Destination: Delhi
Ticket Price: 6800.0
------------------------
Flight ID: 201
Flight Name: AirIndia
Source: Delhi
Destination: pune
Ticket Price: 8600.0
------------------------
Flight ID: 105
Flight Name: Alliance Air
Source: Delhi
Destination: Hyderabad
Ticket Price: 9700.0
------------------------

===== FLIGHT TICKET BOOKING SYSTEM =====
1. Add Flight
2. Display All Flights
3. Search Flight
4. Update Flight
5. Delete Flight
6. Search By Destination
7. Exit
Enter Choice: 3
Enter Flight ID: 201
Flight ID: 201
Flight Name: AirIndia
Source: Delhi
Destination: pune
Ticket Price: 8600.0
------------------------

===== FLIGHT TICKET BOOKING SYSTEM =====
1. Add Flight
2. Display All Flights
3. Search Flight
4. Update Flight
5. Delete Flight
6. Search By Destination
7. Exit
Enter Choice: 4
Enter Flight ID: 
105
Enter New Flight Name: Star Air
Enter New Source: Kolkata
Enter New Destination: Mumbai
Enter New Ticket Price: 8650
Flight updated successfully!

===== FLIGHT TICKET BOOKING SYSTEM =====
1. Add Flight
2. Display All Flights
3. Search Flight
4. Update Flight
5. Delete Flight
6. Search By Destination
7. Exit
Enter Choice: 2
Flight ID: 101
Flight Name: Indigo
Source: Mumbai
Destination: Delhi
Ticket Price: 6800.0
------------------------
Flight ID: 201
Flight Name: AirIndia
Source: Delhi
Destination: pune
Ticket Price: 8600.0
------------------------
Flight ID: 105
Flight Name: Star Air
Source: Kolkata
Destination: Mumbai
Ticket Price: 8650.0
------------------------

===== FLIGHT TICKET BOOKING SYSTEM =====
1. Add Flight
2. Display All Flights
3. Search Flight
4. Update Flight
5. Delete Flight
6. Search By Destination
7. Exit
Enter Choice: 6
Enter Destination: Mumbai
Flight ID: 105
Flight Name: Star Air
Source: Kolkata
Destination: Mumbai
Ticket Price: 8650.0
------------------------

===== FLIGHT TICKET BOOKING SYSTEM =====
1. Add Flight
2. Display All Flights
3. Search Flight
4. Update Flight
5. Delete Flight
6. Search By Destination
7. Exit
Enter Choice: 7
Thank you for using Flight Booking System!

