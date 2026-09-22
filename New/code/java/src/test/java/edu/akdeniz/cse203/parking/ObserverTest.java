package edu.akdeniz.cse203.parking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.akdeniz.cse203.parking.antipatterns.ChattyLevel;
import edu.akdeniz.cse203.parking.antipatterns.ConcreteDisplay;
import edu.akdeniz.cse203.parking.antipatterns.ConcreteLogger;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Week 8: Observer, and the tight coupling it replaces. */
class ObserverTest {

    private static Car carWith(String plate) {
        return new Car(new LicensePlate(plate));
    }

    @Test
    @DisplayName("a level with no subscribers still works")
    void levelWithNoSubscribersStillWorks() {
        var level = new MonitoredLevel("L1", new ParkingLevel(10));

        // No subscribers: the listener list is simply empty.
        assertTrue(level.tryAdmit(carWith("07ABC123")));
        assertEquals(9, level.spacesFree());
    }

    @Test
    @DisplayName("every subscriber is told and the level knows none of them")
    void everySubscriberIsToldAndLevelKnowsNoneOfThem() {
        var level = new MonitoredLevel("L1", new ParkingLevel(3));
        List<String> shown = new ArrayList<>();
        List<String> alerts = new ArrayList<>();

        level.subscribe(e -> shown.add("Free: " + e.spacesFree()));
        level.subscribe(e -> {
            if (e.isFull()) {
                alerts.add(e.levelName() + " full");
            }
        });

        level.tryAdmit(carWith("07AAA111"));
        level.tryAdmit(carWith("07BBB222"));
        level.tryAdmit(carWith("07CCC333"));

        assertEquals(List.of("Free: 2", "Free: 1", "Free: 0"), shown);
        assertEquals(List.of("L1 full"), alerts);
    }

    @Test
    @DisplayName("a subscriber can leave")
    void subscriberCanLeave() {
        var level = new MonitoredLevel("L1", new ParkingLevel(10));
        var seen = new int[1];
        // A named reference, not an inline lambda: two separately-written
        // lambdas would be two different objects, and unsubscribe would remove
        // neither. This is the trap the Week 8 slides warn about.
        Consumer<OccupancyChanged> handler = e -> seen[0]++;

        level.subscribe(handler);
        level.tryAdmit(carWith("07AAA111"));
        level.unsubscribe(handler);
        level.tryAdmit(carWith("07BBB222"));

        assertEquals(1, seen[0], "unsubscribing must actually stop delivery");
    }

    @Test
    @DisplayName("nothing is announced when the vehicle does not fit")
    void nothingAnnouncedWhenVehicleDoesNotFit() {
        var level = new MonitoredLevel("L1", new ParkingLevel(1));
        var seen = new int[1];
        level.subscribe(e -> seen[0]++);

        level.tryAdmit(new Minibus(new LicensePlate("07BUS42")));

        assertEquals(0, seen[0], "a refused vehicle changed nothing, so there is nothing to announce");
    }

    @Test
    @DisplayName("the counterexample forces every caller to supply both collaborators")
    void counterexampleForcesCallerToSupplyBothCollaborators() {
        // A test about parking arithmetic has to build a display and a logger
        // it does not care about, because ChattyLevel demands them.
        var display = new ConcreteDisplay();
        var logger = new ConcreteLogger();
        var chatty = new ChattyLevel(2, display, logger);

        chatty.tryAdmit(1);

        assertEquals("Spaces free: 1", display.lastShown());
        assertEquals(1, logger.lines().size());
    }
}
