package com.amrutha.flightbooking.store;

import com.amrutha.flightbooking.model.Ticket;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileTicketStore implements TicketStore {
    private final Path filePath;

    public FileTicketStore(String filename) {
        this.filePath = Path.of(filename);
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<Ticket> loadAll() throws IOException, ClassNotFoundException {
        if (!Files.exists(filePath)) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(filePath))) {
            Object obj = ois.readObject();
            if (obj instanceof List<?>) {
                return (List<Ticket>) obj;
            }
            return new ArrayList<>();
        }
    }

    @Override
    public void saveAll(List<Ticket> tickets) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(filePath))) {
            oos.writeObject(tickets);
        }
    }
}
