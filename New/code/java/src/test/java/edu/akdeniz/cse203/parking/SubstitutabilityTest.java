package edu.akdeniz.cse203.parking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.akdeniz.cse203.parking.antipatterns.MotorcycleOnlyLevel;
import edu.akdeniz.cse203.parking.antipatterns.OpenParkingLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Week 5: Liskov, and the composition that replaces the bad subclass. */
class SubstitutabilityTest {

    /**
     * The contract every OpenParkingLevel is supposed to honour: if there is
     * room, the vehicle gets in. Run it against a base instance and it passes.
     */
    private static boolean admitsWhenThereIsRoom(OpenParkingLevel level) {
        return level.tryAdmit("Car");
    }

    @Test
    @DisplayName("the base class honours its own contract")
    void baseClassHonoursOwnContract() {
        assertTrue(admitsWhenThereIsRoom(new OpenParkingLevel(10)));
    }

    @Test
    @DisplayName("the subclass breaks it while still compiling")
    void subclassBreaksContract() {
        // Same method, same declared type, empty level - and a different answer.
        // That is a Liskov violation: the caller cannot substitute one for the other.
        assertFalse(admitsWhenThereIsRoom(new MotorcycleOnlyLevel(10)));
    }

    @Test
    @DisplayName("composition keeps fits and permitted as separate questions")
    void compositionSeparatesFitsFromPermitted() {
        var area = new RestrictedArea(new ParkingLevel(10), AdmissionPolicy.onlyType(Motorcycle.class));
        var car = new Car(new LicensePlate("07ABC123"));

        assertFalse(area.tryAdmit(car));
        assertTrue(area.refuse(car).orElseThrow().contains("not permitted"));
        assertEquals(10, area.spacesFree(), "refusing must not consume a bay");
    }

    @Test
    @DisplayName("a restricted area still admits what it permits")
    void restrictedAreaAdmitsWhatItPermits() {
        var area = new RestrictedArea(new ParkingLevel(10), AdmissionPolicy.onlyType(Motorcycle.class));

        assertTrue(area.tryAdmit(new Motorcycle(new LicensePlate("07MOT01"))));
        assertEquals(9, area.spacesFree());
    }

    @Test
    @DisplayName("the two refusal reasons are told apart")
    void refusalReasonsAreToldApart() {
        var full = new RestrictedArea(new ParkingLevel(1), AdmissionPolicy.openToAll());
        full.tryAdmit(new Car(new LicensePlate("07AAA111")));

        assertTrue(full.refuse(new Car(new LicensePlate("07BBB222"))).orElseThrow().contains("No room"));
    }
}
