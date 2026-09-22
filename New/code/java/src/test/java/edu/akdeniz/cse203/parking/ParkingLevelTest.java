package edu.akdeniz.cse203.parking;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ParkingLevelTest {

    private static LicensePlate plate(String text) {
        return new LicensePlate(text);
    }

    @Test
    @DisplayName("a car takes one bay and a minibus takes two")
    void spacesPerVehicleType() {
        assertAll(
                () -> assertEquals(1, new Car(plate("07ABC123")).spacesRequired()),
                () -> assertEquals(1, new Motorcycle(plate("07MOT01")).spacesRequired()),
                () -> assertEquals(2, new Minibus(plate("07BUS42")).spacesRequired()));
    }

    @Test
    @DisplayName("counts space polymorphically without asking the vehicle type")
    void countsSpacePolymorphically() {
        var level = new ParkingLevel(10);

        level.tryAdmit(new Car(plate("07ABC123")));
        level.tryAdmit(new Motorcycle(plate("07MOT01")));
        level.tryAdmit(new Minibus(plate("07BUS42")));

        // Three vehicles, four bays: the minibus counts twice.
        assertEquals(3, level.parked().size());
        assertEquals(4, level.spacesUsed());
    }

    @Test
    @DisplayName("refuses a vehicle that does not fit")
    void refusesVehicleThatDoesNotFit() {
        var level = new ParkingLevel(1);

        assertFalse(level.tryAdmit(new Minibus(plate("07BUS42"))));
        assertEquals(1, level.spacesFree());
    }

    @Test
    @DisplayName("rejects a capacity that is not positive")
    void rejectsNonPositiveCapacity() {
        assertThrows(IllegalArgumentException.class, () -> new ParkingLevel(0));
    }
}
