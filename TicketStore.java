package com.amrutha.flightbooking.store;

	import com.amrutha.flightbooking.model.Ticket;
	import java.io.IOException;
	import java.util.List;

	public interface TicketStore {
	    List<Ticket> loadAll() throws IOException, ClassNotFoundException;
	    void saveAll(List<Ticket> tickets) throws IOException;
	}

