package edu.akdeniz.cse203.parking;

/** A motorcycle. Occupies one bay. */
public final class Motorcycle extends Vehicle {

    /**
     * Creates a motorcycle with the given plate.
     *
     * @param plate the licence plate
     */
    public Motorcycle(LicensePlate plate) {
        super(plate);
    }

    @Override
    public int spacesRequired() {
        return 1;
    }
}
