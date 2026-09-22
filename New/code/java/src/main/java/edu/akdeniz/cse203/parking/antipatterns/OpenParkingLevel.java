package edu.akdeniz.cse203.parking.antipatterns;

import java.util.ArrayList;
import java.util.List;

/**
 * COUNTEREXAMPLE SUPPORT - an unsealed copy of ParkingLevel, so that Week 5 can
 * show what goes wrong when someone subclasses it.
 *
 * <p>The real ParkingLevel is final precisely to prevent this. Leaving a class
 * open is a promise that every subclass will behave like the base, and that is a
 * promise you then have to keep.
 */
public class OpenParkingLevel {

    private final List<String> parked = new ArrayList<>();
    private final int capacity;

    /**
     * Creates a level with the given number of bays.
     *
     * @param capacity total bays
     */
    public OpenParkingLevel(int capacity) {
        this.capacity = capacity;
    }

    /** Returns the total bays on this level. */
    public int capacity() {
        return capacity;
    }

    /** Returns the bays currently occupied. */
    public int spacesUsed() {
        return parked.size();
    }

    /**
     * Admits a vehicle if there is room.
     *
     * @param vehicleKind what kind of vehicle it is
     * @return {@code true} if admitted
     */
    public boolean tryAdmit(String vehicleKind) {
        if (spacesUsed() >= capacity) {
            return false;
        }
        parked.add(vehicleKind);
        return true;
    }
}
