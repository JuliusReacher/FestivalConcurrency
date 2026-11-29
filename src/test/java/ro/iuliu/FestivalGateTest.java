package ro.iuliu;

import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FestivalGateTest {

  @Test
  void takesTicketsInOrderAndEmptiesQueue() {
    // Given
    FestivalGate gate = new FestivalGate();
    gate.validateTicket(TicketType.FULL);
    gate.validateTicket(TicketType.ONE_DAY);
    gate.validateTicket(TicketType.FULL);

    // When
    List<TicketType> tickets = gate.takeTickets();

    // Then
    assertEquals(List.of(TicketType.FULL, TicketType.ONE_DAY, TicketType.FULL), tickets);
    assertTrue(gate.takeTickets().isEmpty());
  }

  @Test
  void rejectsMissingTicketType() {
    // Given
    FestivalGate gate = new FestivalGate();

    // When / Then
    assertThrows(IllegalArgumentException.class, () -> gate.validateTicket(null));
    assertTrue(gate.takeTickets().isEmpty());
  }
}
