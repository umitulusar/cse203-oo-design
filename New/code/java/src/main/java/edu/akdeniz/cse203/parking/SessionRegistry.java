package edu.akdeniz.cse203.parking;

import java.time.Clock;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * Keeps track of who is currently parked.
 *
 * <p>Week 3, Single Responsibility Principle. {@link ParkingLevel} answers "is
 * there room?". This class answers "who is here, and since when?". Those are two
 * different reasons to change, so they are two classes.
 *
 * <p>Note the dependency on {@link java.time.Clock}. Code that calls {@code
 * Instant.now()} directly cannot be tested, because a test cannot decide what
 * "now" is. Java ships this abstraction in the JDK; the C# version of this course
 * defines its own IClock interface, because .NET has no direct equivalent. Same
 * design, different amount of work.
 */
public final class SessionRegistry {

    private final Map<String, ParkingSession> open = new HashMap<>();
    private final Clock clock;
    private int nextTicket = 1;

    /**
     * Creates a registry that reads the time from the given clock.
     *
     * @param clock the time source; use {@code Clock.systemDefaultZone()} in production
     */
    public SessionRegistry(Clock clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    /** Returns how many vehicles are currently parked. */
    public int openCount() {
        return open.size();
    }

    /**
     * Issues a ticket and opens a session for an arriving vehicle.
     *
     * @param vehicle the arriving vehicle
     * @return the newly opened session
     */
    public ParkingSession admit(Vehicle vehicle) {
        Objects.requireNonNull(vehicle, "vehicle");

        var ticket = new Ticket(String.format("T%04d", nextTicket++),
                vehicle.plate(), clock.instant());
        var session = new ParkingSession(ticket, vehicle);
        open.put(ticket.number(), session);
        return session;
    }

    /**
     * Closes the session for a ticket as the vehicle leaves.
     *
     * @param ticketNumber the number printed on the ticket
     * @return the closed session
     * @throws NoSuchElementException if there is no open session for that ticket
     */
    public ParkingSession release(String ticketNumber) {
        var session = open.remove(ticketNumber);
        if (session == null) {
            throw new NoSuchElementException("No open session for ticket " + ticketNumber);
        }

        session.close(clock.instant());
        return session;
    }
}
