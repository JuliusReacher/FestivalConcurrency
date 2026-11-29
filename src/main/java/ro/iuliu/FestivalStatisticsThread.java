package ro.iuliu;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FestivalStatisticsThread extends Thread {
  private final FestivalGate gate;
  private final Map<TicketType, Integer> counts = new HashMap<>();
  private int total;
  private volatile boolean finished;

  public FestivalStatisticsThread(FestivalGate gate) {
    this.gate = gate;
  }

  public void finish() {
    finished = true;
  }

  @Override
  public void run() {
    try {
      boolean lastReport;
      do {
        Thread.sleep(5000);
        lastReport = finished;
        printStatistics();
      } while (!lastReport);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }

  private void printStatistics() {
    List<TicketType> newTickets = gate.takeTickets();
    if (newTickets.isEmpty()) {
      return;
    }

    for (TicketType ticket : newTickets) {
      counts.put(ticket, counts.getOrDefault(ticket, 0) + 1);
    }
    total += newTickets.size();

    System.out.println(total + " people entered");
    for (TicketType type : TicketType.values()) {
      System.out.println(type + ": " + counts.getOrDefault(type, 0));
    }
  }
}
