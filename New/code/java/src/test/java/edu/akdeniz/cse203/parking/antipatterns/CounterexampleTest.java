package edu.akdeniz.cse203.parking.antipatterns;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import edu.akdeniz.cse203.parking.Car;
import edu.akdeniz.cse203.parking.HourlyTariff;
import edu.akdeniz.cse203.parking.LicensePlate;
import edu.akdeniz.cse203.parking.Minibus;
import edu.akdeniz.cse203.parking.Money;
import edu.akdeniz.cse203.parking.ParkingLevel;
import java.math.BigDecimal;
import java.time.Duration;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * These tests assert that the counterexamples really do have the weaknesses the
 * Week 1 and Week 3 lectures claim they have. If someone "fixes" the
 * antipatterns package, these fail and the slides stop being true.
 *
 * <p>One C# test in the original suite is deliberately NOT ported here:
 * "a naive level throws when it meets a kind its switch does not know". In
 * Java, {@code VehicleKind} is a plain enum with exactly three constants, and
 * {@link NaiveParkingLevel#spacesUsed()} is a switch EXPRESSION over it - the
 * compiler requires that switch to be exhaustive. There is no way to reach an
 * "unknown kind" at runtime without first failing to compile, so the failure
 * this test would check for is a compile error, not a throw - it cannot be
 * expressed as a passing JUnit test. See the Week 1 slide notes for the fuller
 * explanation of what Java's compiler does and does not save you here.
 */
class CounterexampleTest {

    @Test
    @DisplayName("naive vehicle accepts a blank plate because nothing checks it")
    void naiveVehicleAcceptsBlankPlate() {
        var vehicle = new NaiveVehicle();
        vehicle.plate = "   ";
        vehicle.kind = VehicleKind.CAR;

        // No exception: the rule does not live with the data.
        assertEquals("   ", vehicle.plate);
    }

    @Test
    @DisplayName("naive vehicle plate can be overwritten by any caller at any time")
    void naiveVehiclePlateIsPubliclyMutable() {
        var vehicle = new NaiveVehicle();
        vehicle.plate = "07ABC123";

        vehicle.plate = "";

        assertEquals("", vehicle.plate);
    }

    @Test
    @DisplayName("the designed version needs no switch at all")
    void designedVersionNeedsNoSwitch() {
        var level = new ParkingLevel(10);
        level.tryAdmit(new Car(new LicensePlate("07ABC123")));
        level.tryAdmit(new Minibus(new LicensePlate("07BUS42")));

        assertEquals(3, level.spacesUsed());
    }

    @Test
    @DisplayName("a getter and setter pair protects nothing")
    void getterAndSetterProtectNothing() {
        var holder = new AccessorOnlyPlate();

        holder.setPlate("   ");

        // Private field, public accessors, and still no rule about a plate.
        assertEquals("   ", holder.getPlate());
    }

    @Test
    @DisplayName("property bag accepts a mistyped key without complaint")
    void propertyBagAcceptsMistypedKey() {
        var bag = new PropertyBagTariff();

        bag.set("perHuor", new BigDecimal("20"));   // typo: nothing checks the name

        assertThrows(NoSuchElementException.class, () -> bag.price(Duration.ofHours(2)));
    }

    @Test
    @DisplayName("property bag accepts the wrong type without complaint")
    void propertyBagAcceptsWrongType() {
        var bag = new PropertyBagTariff();

        bag.set("perHour", "20");   // a string where a BigDecimal was meant

        assertThrows(ClassCastException.class, () -> bag.price(Duration.ofHours(2)));
    }

    @Test
    @DisplayName("the typed design makes both mistakes impossible to write")
    void typedDesignMakesBothMistakesImpossible() {
        // There is no key to mistype and no cast to get wrong: the rate is a
        // constructor argument of a known type.
        var tariff = new HourlyTariff(Money.lira("20"));

        assertEquals(Money.lira("40"), tariff.priceFor(Duration.ofHours(2)));
    }
}
