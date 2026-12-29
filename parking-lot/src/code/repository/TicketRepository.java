package code.repository;

import code.exception.TicketNotFoundException;
import code.model.Ticket;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class TicketRepository {

    private HashMap<Integer, Ticket> tickets;
    private static int idCounter = 1;
    public TicketRepository(){
        this.tickets = new HashMap<>();
    }

    public TicketRepository(HashMap<Integer, Ticket> tickets) {
        this.tickets = tickets;
    }

    public Ticket getById(int id) {
        if (tickets.containsKey(id)) {
            return tickets.get(id);
        } else {
            throw new TicketNotFoundException("Ticket with id: " + id + " not found");
        }
    }

    public Ticket save(Ticket ticket) {
        if (ticket.getId() == 0) {
            ticket.setId(idCounter++);
        }

        tickets.put(ticket.getId(), ticket);
        return ticket;
    }

    public void delete(int ticketId) {
        tickets.remove(ticketId);
    }

    public List<Ticket> getAllTickets() {
        return new ArrayList<>(tickets.values());
    }
}
