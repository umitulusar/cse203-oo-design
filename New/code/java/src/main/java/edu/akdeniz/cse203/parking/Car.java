package edu.akdeniz.cse203.parking;

/** An ordinary car. Occupies one bay. */
public final class Car extends Vehicle {

    /**
     * Creates a car with the given plate.
     *
     * @param plate the licence plate
     */
    public Car(LicensePlate plate) {
        super(plate);
    }

    @Override
    public int spacesRequired() {
        return 1;
    }
}
