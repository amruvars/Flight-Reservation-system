package com.amrutha.flightbooking.ui;

import com.amrutha.flightbooking.model.Ticket;
import com.amrutha.flightbooking.service.BookingService;
import com.amrutha.flightbooking.store.FileTicketStore;
// If you want no persistence for quick tests, switch to:
// import com.amrutha.flightbooking.store.InMemoryTicketStore;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class App {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Persist tickets in a file named "tickets.db" in the project root
        BookingService service = new BookingService(new FileTicketStore("tickets.db"));
        // For tests without persistence:
        // BookingService service = new BookingService(new InMemoryTicketStore());

        int choice;
        do {
            printMenu();
            choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1 -> doBook(service);
                case 2 -> doViewAll(service);
                case 3 -> doCancel(service);
                case 4 -> doFindById(service);
                case 5 -> doSearchByPassenger(service);
                case 6 -> System.out.println("Goodbye! ✈");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);
    }

    private static void printMenu() {
        System.out.println("\n==== Flight Ticket Booking System ====");
        System.out.println("1. Book Ticket");
        System.out.println("2. View All Tickets");
        System.out.println("3. Cancel Ticket");
        System.out.println("4. Find Ticket by ID");
        System.out.println("5. Search Tickets by Passenger");
        System.out.println("6. Exit");
    }

    private static void doBook(BookingService service) {
        System.out.print("Passenger Name: ");
        String passenger = sc.nextLine().trim();
        System.out.print("Flight Name: ");
        String flight = sc.nextLine().trim();
        System.out.print("Source: ");
        String source = sc.nextLine().trim();
        System.out.print("Destination: ");
        String destination = sc.nextLine().trim();

        if (passenger.isEmpty() || flight.isEmpty() || source.isEmpty() || destination.isEmpty()) {
            System.out.println("All fields are required.");
            return;
        }

        Ticket t = service.book(passenger, flight, source, destination);
        System.out.println("✅ Ticket booked successfully! " + t);
    }

    private static void doViewAll(BookingService service) {
        List<Ticket> list = service.listAll();
        if (list.isEmpty()) {
            System.out.println("No tickets booked yet.");
        } else {
            System.out.println("---- Tickets ----");
            list.forEach(System.out::println);
        }
    }

    private static void doCancel(BookingService service) {
        int id = readInt("Enter Ticket ID to cancel: ");
        boolean ok = service.cancel(id);
        System.out.println(ok ? "❌ Ticket canceled." : "Ticket not found.");
    }

    private static void doFindById(BookingService service) {
        int id = readInt("Enter Ticket ID: ");
        Optional<Ticket> t = service.findById(id);
        System.out.println(t.map(Object::toString).orElse("Ticket not found."));
    }

    private static void doSearchByPassenger(BookingService service) {
        System.out.print("Enter part of passenger name: ");
        String q = sc.nextLine().trim();
        List<Ticket> results = service.searchByPassenger(q);
        if (results.isEmpty()) {
            System.out.println("No tickets match your search.");
        } else {
            results.forEach(System.out::println);
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(sc.nextLine().trim());
                return value;
            } catch (NumberFormatException | InputMismatchException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
