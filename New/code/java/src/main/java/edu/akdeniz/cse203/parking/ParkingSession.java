package edu.akdeniz.cse203.parking;

import java.time.Duration;
import java.time.Instant;
import java.util.Objects;

/**
 * One stay: a vehicle enters, occupies space, and eventually leaves.
 *
 * <p>The verbs in the Week 2 use case - enter, leave - became the two methods
 * that change this object. Everything else about it is derived, not stored.
 */
public final class ParkingSession {

    private final Ticket ticket;
    private final Vehicle vehicle;
    private Instant exitTime;

    /**
     * Opens a session for a vehicle that has just entered.
     *
     * @param ticket  the ticket issued at the barrier
     * @param vehicle the vehicle it was issued to
     * @throws IllegalArgumentException if the ticket was issued to another plate
     */
    public ParkingSession(Ticket ticket, Vehicle vehicle) {
        this.ticket = Objects.requireNonNull(ticket, "ticket");
        this.vehicle = Objects.requireNonNull(vehicle, "vehicle");

        if (!ticket.plate().equals(vehicle.plate())) {
            throw new IllegalArgumentException("Ticket " + ticket.number()
                    + " was issued to " + ticket.plate() + ", not " + vehicle.plate());
        }
    }

    /** Returns the ticket issued when the vehicle entered. */
    public Ticket ticket() {
        return ticket;
    }

    /** Returns the vehicle occupying the space. */
    public Vehicle vehicle() {
        return vehicle;
    }

    /** Returns when the vehicle entered. */
    public Instant entryTime() {
        return ticket.issuedAt();
    }

    /** Returns whether the vehicle is still parked. */
    public boolean isOpen() {
        return exitTime == null;
    }

    /**
     * Closes the session as the vehicle leaves.
     *
     * @param when the moment of departure
     * @return how long the vehicle stayed
     * @throws IllegalStateException    if the session is already closed
     * @throws IllegalArgumentException if departure is before arrival
     */
    public Duration close(Instant when) {
        Objects.requireNonNull(when, "when");
        if (!isOpen()) {
            throw new IllegalStateException(
                    "Session for " + ticket.number() + " was already closed at " + exitTime);
        }
        if (when.isBefore(entryTime())) {
            throw new IllegalArgumentException("A vehicle cannot leave before it arrived.");
        }

        exitTime = when;
        return stay();
    }

    /** Returns the completed stay, or zero while the session is still open. */
    public Duration stay() {
        return exitTime == null ? Duration.ZERO : Duration.between(entryTime(), exitTime);
    }

    /**
     * Returns how long the vehicle has been parked as at the given moment.
     *
     * <p>A closed session ignores {@code now}: its stay is already fixed.
     *
     * @param now the moment to measure against
     * @return the stay so far
     */
    public Duration stayAsAt(Instant now) {
        return Duration.between(entryTime(), exitTime == null ? now : exitTime);
    }
}
