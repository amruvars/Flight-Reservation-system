package com.amrutha.flightbooking.model;
import java.io.Serializable;

public class Ticket implements Serializable{
	 private static final long serialVersionUID = 1L;

	    private static int nextId = 1;

	    private final int ticketId;
	    private String passengerName;
	    private String flightName;
	    private String source;
	    private String destination;

	    public Ticket(String passengerName, String flightName, String source, String destination) {
	        this.ticketId = nextId++;
	        this.passengerName = passengerName;
	        this.flightName = flightName;
	        this.source = source;
	        this.destination = destination;
	    }
	    public int getTicketId() { return ticketId; }
	    public String getPassengerName() { return passengerName; }
	    public String getFlightName() { return flightName; }
	    public String getSource() { return source; }
	    public String getDestination() { return destination; }

	    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }
	    public void setFlightName(String flightName) { this.flightName = flightName; }
	    public void setSource(String source) { this.source = source; }
	    public void setDestination(String destination) { this.destination = destination; }

	    public static void setNextId(int next) {
	        if (next > nextId) nextId = next;
	    }

	    @Override
	    public String toString() {
	        return "Ticket ID: " + ticketId +
	               " | Passenger: " + passengerName +
	               " | Flight: " + flightName +
	               " | From: " + source +
	               " | To: " + destination;
	    }
	}
