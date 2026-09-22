package edu.akdeniz.cse203.parking;

import java.util.ArrayList;
import java.util.List;

/**
 * A receipt sender that posts nothing and remembers everything.
 *
 * <p>Week 6: the second test double in the course, and the reason
 * {@link ReceiptSender} exists. Real delivery reaches outside the program; a
 * test needs to see what WOULD have been sent.
 */
final class RecordingReceiptSender implements ReceiptSender {

    private final List<Sent> sent = new ArrayList<>();

    List<Sent> sent() {
        return List.copyOf(sent);
    }

    @Override
    public void send(Ticket ticket, Money amount) {
        sent.add(new Sent(ticket, amount));
    }

    /** One recorded delivery. */
    record Sent(Ticket ticket, Money amount) {
    }
}
