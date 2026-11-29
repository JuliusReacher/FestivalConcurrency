package ro.iuliu;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class FestivalGate {
  private final Queue<TicketType> tickets = new ArrayDeque<>();

  public synchronized void validateTicket(TicketType ticketType) {
    if (ticketType == null) {
      throw new IllegalArgumentException("Ticket type is required");
    }
    tickets.add(ticketType);
  }

  public synchronized List<TicketType> takeTickets() {
    List<TicketType> newTickets = new ArrayList<>(tickets);
    tickets.clear();
    return newTickets;
  }
}
