package edu.akdeniz.cse203.parking;

/** A campus minibus. Too long for one bay, so it occupies two. */
public final class Minibus extends Vehicle {

    /**
     * Creates a minibus with the given plate.
     *
     * @param plate the licence plate
     */
    public Minibus(LicensePlate plate) {
        super(plate);
    }

    @Override
    public int spacesRequired() {
        return 2;
    }
}
