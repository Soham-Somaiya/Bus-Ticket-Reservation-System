package busreservation.service;

import busreservation.model.Ticket;
import java.io.*;
import java.util.*;

public class TicketManager {
    private static final String FILE_PATH = "tickets.txt";

    public List<Ticket> loadTickets() {
        List<Ticket> tickets = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(", ");
                if (parts.length == 6) {
                    tickets.add(new Ticket(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]));
                }
            }
        } catch (IOException e) {
            System.out.println("No existing ticket file found, creating new one.");
        }
        return tickets;
    }

    public void saveTickets(List<Ticket> tickets) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Ticket t : tickets) {
                writer.write(t.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void addTicket(Ticket ticket) {
        List<Ticket> tickets = loadTickets();
        tickets.add(ticket);
        saveTickets(tickets);
    }

    public void cancelTicket(String ticketId) {
        List<Ticket> tickets = loadTickets();
        tickets.removeIf(t -> t.getTicketId().equals(ticketId));
        saveTickets(tickets);
    }
}
