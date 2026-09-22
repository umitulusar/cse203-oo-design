package edu.akdeniz.cse203.parking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.Duration;
import java.time.Instant;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Week 6: dependency inversion, and what it makes possible in a test. */
class ExitTerminalTest {

    private static final Instant NINE = Instant.parse("2026-03-02T06:00:00Z");

    @Test
    @DisplayName("settling prices the stay and sends one receipt")
    void settlingPricesStayAndSendsReceipt() {
        var clock = new MutableFixedClock(NINE);
        var receipts = new RecordingReceiptSender();
        var park = CarPark.build(clock, receipts);

        var session = park.sessions().admit(new Car(new LicensePlate("07ABC123")));
        clock.advance(Duration.ofHours(3));

        var charged = park.terminal().settle(session.ticket().number(), "Hourly");

        assertEquals(Money.lira("60"), charged);
        assertEquals(1, receipts.sent().size());
        assertEquals(Money.lira("60"), receipts.sent().get(0).amount());
    }

    @Test
    @DisplayName("staff are charged nothing and still get a receipt")
    void staffChargedNothing() {
        var clock = new MutableFixedClock(NINE);
        var receipts = new RecordingReceiptSender();
        var park = CarPark.build(clock, receipts);

        var session = park.sessions().admit(new Car(new LicensePlate("07STF01")));
        clock.advance(Duration.ofHours(9));

        assertEquals(Money.ZERO, park.terminal().settle(session.ticket().number(), "Staff"));
        assertEquals(1, receipts.sent().size());
    }

    @Test
    @DisplayName("the daily cap applies to a long stay")
    void dailyCapAppliesToLongStay() {
        var clock = new MutableFixedClock(NINE);
        var receipts = new RecordingReceiptSender();
        var park = CarPark.build(clock, receipts);

        var session = park.sessions().admit(new Car(new LicensePlate("07LNG99")));
        clock.advance(Duration.ofHours(10));

        // Ten started hours would be 200 TL uncapped.
        assertEquals(Money.lira("120"), park.terminal().settle(session.ticket().number(), "DailyCap"));
    }

    @Test
    @DisplayName("the terminal never mentions a concrete clock or sender")
    void terminalMentionsNoConcreteType() {
        // Both collaborators here are test doubles. ExitTerminal cannot tell,
        // because it only ever sees the interfaces.
        var park = CarPark.build(new MutableFixedClock(NINE), new RecordingReceiptSender());

        assertNotNull(park.terminal());
    }
}
