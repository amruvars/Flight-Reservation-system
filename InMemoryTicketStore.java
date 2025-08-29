package com.amrutha.flightbooking.store;

import com.amrutha.flightbooking.model.Ticket;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class InMemoryTicketStore implements TicketStore {
    private final List<Ticket> data = new ArrayList<>();

    @Override
    public List<Ticket> loadAll() {
        return new ArrayList<>(data);
    }

    @Override
    public void saveAll(List<Ticket> tickets) throws IOException {
        data.clear();
        data.addAll(tickets);
    }
}
