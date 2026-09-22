package edu.akdeniz.cse203.parking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import edu.akdeniz.cse203.parking.antipatterns.GlobalClock;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Week 7: factory methods and the Singleton problem.
 *
 * <p>The C# version of this test class also covers records-plus-{@code with}
 * replacing a Builder for a bag of optional settings. That comparison is
 * deliberately NOT ported here: Java records have no copy-and-modify syntax,
 * so the Java-idiomatic answer to "five optional settings" is a Builder, not
 * a record - see the Week 7 slides. Faking a {@code with}-style test in Java
 * would misrepresent the language rather than exercise it.
 */
class CreationTest {

    @ParameterizedTest
    @CsvSource({"CAR, 1", "mc, 1", "Minibus, 2"})
    @DisplayName("the factory turns barrier data into a typed vehicle")
    void factoryTurnsBarrierDataIntoTypedVehicle(String kind, int bays) {
        var vehicle = Vehicles.fromBarrier("07abc123", kind);

        assertEquals(bays, vehicle.spacesRequired());
        assertEquals("07ABC123", vehicle.plate().value());
    }

    @Test
    @DisplayName("the factory rejects a classification it does not know")
    void factoryRejectsUnknownClassification() {
        assertThrows(IllegalArgumentException.class, () -> Vehicles.fromBarrier("07ABC123", "HOVERCRAFT"));
    }

    @Test
    @DisplayName("the singleton leaks state between callers")
    void singletonLeaksStateBetweenCallers() {
        GlobalClock.resetForTests();

        // One unrelated piece of code adjusts the global clock...
        GlobalClock.instance().setOffset(Duration.ofDays(365));

        // ...and every other caller silently sees it. Nothing declared this dependency.
        assertEquals(1971, GlobalClock.instance().now().atZone(ZoneOffset.UTC).getYear());

        GlobalClock.resetForTests();
    }

    @Test
    @DisplayName("the injected clock has no such problem")
    void injectedClockHasNoSuchProblem() {
        Clock mine = Clock.fixed(Instant.parse("2027-03-02T09:00:00Z"), ZoneOffset.UTC);
        Clock yours = Clock.fixed(Instant.parse("1999-01-01T00:00:00Z"), ZoneOffset.UTC);

        // Two independently-fixed clocks, no shared state - unlike GlobalClock above.
        assertEquals(1999, yours.instant().atZone(ZoneOffset.UTC).getYear());
        assertEquals(2027, mine.instant().atZone(ZoneOffset.UTC).getYear());
    }
}
