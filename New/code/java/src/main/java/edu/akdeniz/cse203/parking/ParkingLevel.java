package edu.akdeniz.cse203.parking;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * One level of the car park, with a fixed number of bays.
 *
 * <p>This is the payoff for the abstract {@link Vehicle}: nothing here asks what
 * kind of vehicle it is holding. Adding a new vehicle type does not change a
 * single line of this class - which is the Open-Closed Principle, arriving in
 * Week 4 before we have a name for it.
 */
public final class ParkingLevel {

    private final List<Vehicle> parked = new ArrayList<>();
    private final int capacity;

    /**
     * Creates a level with the given number of bays.
     *
     * @param capacity total bays, must be positive
     * @throws IllegalArgumentException if capacity is not positive
     */
    public ParkingLevel(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        this.capacity = capacity;
    }

    /** Returns the total number of bays on this level. */
    public int capacity() {
        return capacity;
    }

    /** Returns the number of bays currently occupied. */
    public int spacesUsed() {
        return parked.stream().mapToInt(Vehicle::spacesRequired).sum();
    }

    /** Returns the number of bays still available. */
    public int spacesFree() {
        return capacity - spacesUsed();
    }

    /** Returns the vehicles currently parked, in arrival order. */
    public List<Vehicle> parked() {
        return List.copyOf(parked);
    }

    /**
     * Admits a vehicle if it fits.
     *
     * @param vehicle the arriving vehicle, never {@code null}
     * @return {@code true} if the vehicle was admitted, otherwise {@code false}
     */
    public boolean tryAdmit(Vehicle vehicle) {
        Objects.requireNonNull(vehicle, "vehicle");

        if (vehicle.spacesRequired() > spacesFree()) {
            return false;
        }

        parked.add(vehicle);
        return true;
    }
}
