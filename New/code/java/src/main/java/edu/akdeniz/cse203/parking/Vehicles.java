package edu.akdeniz.cse203.parking;

import java.util.Locale;

/**
 * Creates vehicles from the data a barrier actually has.
 *
 * <p>Week 7: a static factory method, which is the form of "factory" you will
 * reach for nine times out of ten. Note what it buys over a constructor: a name
 * that says what it does, validation of the caller's string, and the freedom to
 * return a cached or different type later without changing callers.
 *
 * <p>Note also that this switch is fine. It sits at the BOUNDARY, converting
 * untyped outside data into typed objects exactly once. The switch we removed in
 * Week 4 was in the middle of the system, where the type was already known.
 */
public final class Vehicles {

    private Vehicles() {
    }

    /**
     * Creates a vehicle from a plate and the barrier's classification.
     *
     * @param plate          the plate the camera read
     * @param classification what the barrier thinks it is
     * @return the vehicle
     * @throws IllegalArgumentException if the classification is not recognised
     */
    public static Vehicle fromBarrier(String plate, String classification) {
        var licensePlate = new LicensePlate(plate);
        var kind = classification == null ? "" : classification.trim().toUpperCase(Locale.ROOT);

        return switch (kind) {
            case "CAR" -> new Car(licensePlate);
            case "MOTORCYCLE", "MC" -> new Motorcycle(licensePlate);
            case "MINIBUS", "BUS" -> new Minibus(licensePlate);
            default -> throw new IllegalArgumentException(
                    "Barrier sent an unknown classification: " + classification);
        };
    }
}
