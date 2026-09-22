package edu.akdeniz.cse203.parking.antipatterns;

import static org.junit.jupiter.api.Assertions.assertEquals;

import edu.akdeniz.cse203.parking.Car;
import edu.akdeniz.cse203.parking.LicensePlate;
import edu.akdeniz.cse203.parking.Minibus;
import edu.akdeniz.cse203.parking.ParkingLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * These tests assert that the counterexamples really do have the weaknesses the
 * Week 1 lecture claims they have. If someone "fixes" the antipatterns package,
 * these fail and the slides stop being true.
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
}
