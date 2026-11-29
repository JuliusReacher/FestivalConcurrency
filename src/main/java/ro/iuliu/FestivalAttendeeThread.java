package ro.iuliu;

public class FestivalAttendeeThread extends Thread {
  private final TicketType ticketType;
  private final FestivalGate gate;

  public FestivalAttendeeThread(TicketType ticketType, FestivalGate gate) {
    this.ticketType = ticketType;
    this.gate = gate;
  }

  @Override
  public void run() {
    try {
      Thread.sleep(1 + (int) (Math.random() * 8000));
      gate.validateTicket(ticketType);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}
