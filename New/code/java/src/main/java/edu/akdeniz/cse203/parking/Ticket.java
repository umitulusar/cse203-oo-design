package edu.akdeniz.cse203.parking;

import java.time.Instant;

/**
 * The ticket a driver takes at the barrier.
 *
 * <p>A noun straight out of the Week 2 use case: "the barrier issues a ticket".
 * It is a record because it is a fact about a moment, not a thing that changes -
 * a ticket that has been issued never becomes a different ticket.
 *
 * @param number   the ticket number printed at the barrier
 * @param plate    the plate read on entry
 * @param issuedAt when the barrier issued it
 */
public record Ticket(String number, LicensePlate plate, Instant issuedAt) {

    @Override
    public String toString() {
        return "Ticket " + number + " (" + plate + ")";
    }
}
