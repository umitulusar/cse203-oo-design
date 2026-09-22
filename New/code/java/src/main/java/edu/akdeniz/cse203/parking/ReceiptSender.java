package edu.akdeniz.cse203.parking;

/**
 * Delivers a receipt to a driver, somehow.
 *
 * <p>Week 6: one member, because exactly one caller needs exactly this. Compare
 * with the nine-member counterexample in the antipatterns package.
 *
 * <p>It is also the second dependency in this course that exists because the
 * real implementation reaches outside the program - printing, emailing, or
 * calling a service. Like the clock, it is here so a test can watch what
 * happened.
 */
@FunctionalInterface
public interface ReceiptSender {

    /**
     * Delivers a receipt for a completed, priced stay.
     *
     * @param ticket the ticket being settled
     * @param amount what was charged
     */
    void send(Ticket ticket, Money amount);
}
