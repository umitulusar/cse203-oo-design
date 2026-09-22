package edu.akdeniz.cse203.parking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SessionRegistryTest {

    private static final Instant NINE = Instant.parse("2026-03-02T06:00:00Z");

    /**
     * A clock a test can control. Java ships {@link Clock#fixed} for exactly this,
     * so no test double has to be written by hand.
     */
    private static Clock fixedAt(Instant moment) {
        return Clock.fixed(moment, ZoneOffset.UTC);
    }

    @Test
    @DisplayName("admitting issues a ticket timed by the clock")
    void admittingIssuesTicket() {
        var registry = new SessionRegistry(fixedAt(NINE));

        var session = registry.admit(new Car(new LicensePlate("07ABC123")));

        assertEquals(NINE, session.entryTime());
        assertTrue(session.isOpen());
        assertEquals(1, registry.openCount());
    }

    @Test
    @DisplayName("releasing closes the session and measures the stay")
    void releasingClosesSession() {
        var entryClock = fixedAt(NINE);
        var registry = new SessionRegistry(entryClock);
        var session = registry.admit(new Car(new LicensePlate("07ABC123")));

        // A second registry view of the same session, two and a half hours later.
        session.close(NINE.plus(Duration.ofMinutes(150)));

        assertFalse(session.isOpen());
        assertEquals(Duration.ofMinutes(150), session.stay());
    }

    @Test
    @DisplayName("an unknown ticket cannot be released")
    void unknownTicketCannotBeReleased() {
        var registry = new SessionRegistry(fixedAt(NINE));

        assertThrows(NoSuchElementException.class, () -> registry.release("T9999"));
    }

    @Test
    @DisplayName("a session cannot be closed twice")
    void sessionCannotBeClosedTwice() {
        var registry = new SessionRegistry(fixedAt(NINE));
        var session = registry.admit(new Car(new LicensePlate("07ABC123")));
        registry.release(session.ticket().number());

        assertThrows(IllegalStateException.class, () -> session.close(NINE));
    }

    @Test
    @DisplayName("a ticket cannot be paired with a different vehicle")
    void ticketMustMatchVehicle() {
        var ticket = new Ticket("T0001", new LicensePlate("07ABC123"), NINE);
        var otherCar = new Car(new LicensePlate("07ZZZ999"));

        assertThrows(IllegalArgumentException.class, () -> new ParkingSession(ticket, otherCar));
    }
}
