package edu.akdeniz.cse203.parking;

import java.util.Objects;

/**
 * The machine a driver pays at on the way out.
 *
 * <p>Week 6, Dependency Inversion. This is a high-level policy class: it knows
 * the SEQUENCE - close the session, price it, deliver a receipt - and nothing
 * else.
 *
 * <p>Every collaborator arrives through the constructor as an abstraction. It
 * has no idea whether the clock is real, whether the receipt is printed or
 * emailed, or which tariffs exist. That is what "depend on abstractions, not
 * details" buys: this class is finished, and the details can keep changing.
 */
public final class ExitTerminal {

    private final SessionRegistry sessions;
    private final TariffBook tariffs;
    private final ReceiptSender receipts;

    /**
     * Wires the terminal to its collaborators.
     *
     * @param sessions tracks who is parked
     * @param tariffs  what the car park charges
     * @param receipts how a receipt reaches the driver
     */
    public ExitTerminal(SessionRegistry sessions, TariffBook tariffs, ReceiptSender receipts) {
        this.sessions = Objects.requireNonNull(sessions, "sessions");
        this.tariffs = Objects.requireNonNull(tariffs, "tariffs");
        this.receipts = Objects.requireNonNull(receipts, "receipts");
    }

    /**
     * Settles a stay and lets the driver out.
     *
     * @param ticketNumber the number printed on the ticket
     * @param tariffName   which tariff applies
     * @return the amount charged
     */
    public Money settle(String ticketNumber, String tariffName) {
        var session = sessions.release(ticketNumber);
        var amount = tariffs.priceFor(tariffName, session);
        receipts.send(session.ticket(), amount);
        return amount;
    }
}
