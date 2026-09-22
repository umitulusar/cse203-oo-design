package edu.akdeniz.cse203.parking.antipatterns;

import java.util.ArrayList;
import java.util.List;

/**
 * COUNTEREXAMPLE - do not copy. The same feature as
 * {@code edu.akdeniz.cse203.parking.ParkingLevel}, written without polymorphism.
 *
 * <p>This class knows the name of every vehicle type in the system. Adding one
 * more means editing this file - and every other file that switches on
 * {@link VehicleKind}. That is the cost the abstract Vehicle removes.
 */
public final class NaiveParkingLevel {

    private final List<NaiveVehicle> parked = new ArrayList<>();
    private final int capacity;

    /**
     * Creates a level with the given number of bays.
     *
     * @param capacity total bays
     */
    public NaiveParkingLevel(int capacity) {
        this.capacity = capacity;
    }

    /** Returns the total number of bays on this level. */
    public int capacity() {
        return capacity;
    }

    /** Returns the number of bays currently occupied. */
    public int spacesUsed() {
        var used = 0;
        for (var vehicle : parked) {
            // Every new vehicle type reopens this switch.
            used += switch (vehicle.kind) {
                case MOTORCYCLE -> 1;
                case CAR -> 1;
                case MINIBUS -> 2;
            };
        }
        return used;
    }

    /**
     * Admits a vehicle without checking anything at all.
     *
     * @param vehicle the arriving vehicle
     */
    public void admit(NaiveVehicle vehicle) {
        parked.add(vehicle);
    }
}
