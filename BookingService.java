package com.amrutha.flightbooking.service;

import com.amrutha.flightbooking.model.Ticket;
import com.amrutha.flightbooking.store.TicketStore;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class BookingService {
    private final TicketStore store;
    private final List<Ticket> tickets = new ArrayList<>();

    public BookingService(TicketStore store) {
        this.store = store;
        try {
            tickets.addAll(store.loadAll());
            // Set next Ticket ID correctly after loading
            int maxId = tickets.stream().mapToInt(Ticket::getTicketId).max().orElse(0);
            Ticket.setNextId(maxId + 1);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Note: starting with empty ticket store (" + e.getMessage() + ")");
        }
    }

    public Ticket book(String passenger, String flight, String source, String destination) {
        Ticket t = new Ticket(passenger, flight, source, destination);
        tickets.add(t);
        persist();
        return t;
    }

    public boolean cancel(int ticketId) {
        Optional<Ticket> match = tickets.stream()
                .filter(t -> t.getTicketId() == ticketId)
                .findFirst();
        if (match.isPresent()) {
            tickets.remove(match.get());
            persist();
            return true;
        }
        return false;
    }

    public List<Ticket> listAll() {
        return Collections.unmodifiableList(tickets);
    }

    public Optional<Ticket> findById(int id) {
        return tickets.stream().filter(t -> t.getTicketId() == id).findFirst();
    }

    public List<Ticket> searchByPassenger(String namePart) {
        String q = namePart.toLowerCase();
        return tickets.stream()
                .filter(t -> t.getPassengerName().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }

    private void persist() {
        try {
            store.saveAll(tickets);
        } catch (IOException e) {
            System.err.println("Warning: failed to save tickets: " + e.getMessage());
        }
    }
}
