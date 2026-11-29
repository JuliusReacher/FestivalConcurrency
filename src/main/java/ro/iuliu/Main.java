package ro.iuliu;

import java.util.Random;

public class Main {
  public static void main(String[] args) throws InterruptedException {
    FestivalGate gate = new FestivalGate();
    FestivalStatisticsThread statistics = new FestivalStatisticsThread(gate);
    FestivalAttendeeThread[] attendees = new FestivalAttendeeThread[100];
    TicketType[] ticketTypes = TicketType.values();
    Random random = new Random();

    statistics.start();

    try {
      for (int i = 0; i < attendees.length; i++) {
        TicketType ticketType = ticketTypes[random.nextInt(ticketTypes.length)];
        attendees[i] = new FestivalAttendeeThread(ticketType, gate);
        attendees[i].start();
      }

      for (FestivalAttendeeThread attendee : attendees) {
        attendee.join();
      }
    } finally {
      statistics.finish();
    }

    statistics.join();
  }
}
