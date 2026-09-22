package edu.akdeniz.cse203.parking;

import java.util.Objects;

/**
 * Something that can occupy space in the car park.
 *
 * <p>Abstract because "a vehicle" is never parked - a car or a minibus is. The
 * base class holds what every vehicle has (a plate) and declares what every
 * vehicle must answer (how much space it needs) without deciding the answer.
 */
public abstract class Vehicle {

    private final LicensePlate plate;

    /**
     * Initialises the shared state every vehicle has.
     *
     * @param plate the vehicle's licence plate, never {@code null}
     */
    protected Vehicle(LicensePlate plate) {
        this.plate = Objects.requireNonNull(plate, "plate");
    }

    /** Returns how many standard bays this vehicle occupies. */
    public abstract int spacesRequired();

    /** Returns the vehicle's licence plate. */
    public LicensePlate plate() {
        return plate;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + plate;
    }
}
