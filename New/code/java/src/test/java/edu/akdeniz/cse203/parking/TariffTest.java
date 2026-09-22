package edu.akdeniz.cse203.parking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import edu.akdeniz.cse203.parking.antipatterns.NaiveTariffCalculator;
import edu.akdeniz.cse203.parking.antipatterns.TariffKind;
import java.time.Duration;
import java.time.Instant;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * One C# test in the original suite is deliberately NOT ported here:
 * "counterexample throws on a tariff nobody added a case for", which builds
 * an out-of-range enum value via {@code (TariffKind)99}. C# enums are backed
 * by an underlying integer, so that cast compiles and produces a value the
 * switch's {@code default} arm catches at runtime. Java enums are not
 * integer-backed - there is no cast, reflective or otherwise, that produces a
 * {@code TariffKind} value outside its three declared constants, so this
 * failure mode does not exist to test. See the Week 4 slide notes for the
 * same point made about {@code NaiveParkingLevel} in Week 1.
 */
class TariffTest {

    private static final Money PER_HOUR = Money.lira("20");

    @ParameterizedTest
    @CsvSource({"30, 20", "60, 20", "66, 40", "180, 60"})
    @DisplayName("hourly charges every started hour")
    void hourlyChargesEveryStartedHour(long minutes, String expected) {
        var tariff = new HourlyTariff(PER_HOUR);

        assertEquals(Money.lira(expected), tariff.priceFor(Duration.ofMinutes(minutes)));
    }

    @Test
    @DisplayName("daily cap never exceeds the ceiling")
    void dailyCapNeverExceedsCeiling() {
        var tariff = new DailyCapTariff(new HourlyTariff(PER_HOUR), Money.lira("120"));

        // Ten started hours would be 200 TL uncapped.
        assertEquals(Money.lira("120"), tariff.priceFor(Duration.ofHours(10)));
    }

    @Test
    @DisplayName("daily cap leaves a short stay alone")
    void dailyCapLeavesShortStayAlone() {
        var tariff = new DailyCapTariff(new HourlyTariff(PER_HOUR), Money.lira("120"));

        assertEquals(Money.lira("40"), tariff.priceFor(Duration.ofHours(2)));
    }

    @Test
    @DisplayName("a lambda is a strategy too")
    void aLambdaIsAStrategy() {
        // Tariff is a functional interface, so the lambda IS the strategy.
        Tariff flatFive = stay -> Money.lira("5");

        assertEquals(Money.lira("5"), flatFive.priceFor(Duration.ofHours(9)));
    }

    @Test
    @DisplayName("staff park free")
    void staffParkFree() {
        assertEquals(Money.ZERO, new FreeTariff("Staff").priceFor(Duration.ofDays(2)));
    }

    @Test
    @DisplayName("a new tariff needs no change to any existing class")
    void addingATariffChangesNothing() {
        var book = TariffBook.of(
                new HourlyTariff(PER_HOUR),
                new FreeTariff("Staff"),
                Tariff.named("NightRate",
                        stay -> Money.lira("8").times(HourlyTariff.startedHours(stay))));

        var session = closedSessionOf(Duration.ofHours(3));

        assertEquals(3, book.names().size());
        assertEquals(Money.lira("24"), book.priceFor("NightRate", session));
    }

    @Test
    @DisplayName("the tariff book rejects two tariffs with one name")
    void rejectsDuplicateNames() {
        assertThrows(IllegalArgumentException.class,
                () -> TariffBook.of(new FreeTariff("Staff"), new FreeTariff("staff")));
    }

    @Test
    @DisplayName("counterexample agrees with the designed version until it must change")
    void counterexampleAgreesWithDesignedVersionUntilItMustChange() {
        var naive = NaiveTariffCalculator.price(TariffKind.HOURLY, Duration.ofHours(3));
        var designed = new HourlyTariff(PER_HOUR).priceFor(Duration.ofHours(3));

        // Same answer today - but compareTo, not equals: the two sides have
        // different BigDecimal scales (naive is unscaled, Money is always
        // scaled to 2dp), and BigDecimal.equals() is scale-sensitive. This is
        // the exact gotcha the Week 3 slides warn about, showing up here
        // instead. The difference that matters is what happens when a
        // tariff is added, not how the two ever-so-slightly differ today.
        assertEquals(0, naive.compareTo(designed.amount()));
    }

    private static ParkingSession closedSessionOf(Duration stay) {
        var entry = Instant.parse("2026-03-02T06:00:00Z");
        var plate = new LicensePlate("07ABC123");
        var session = new ParkingSession(new Ticket("T0001", plate, entry), new Car(plate));
        session.close(entry.plus(stay));
        return session;
    }
}
