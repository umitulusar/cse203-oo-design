package edu.akdeniz.cse203.parking.antipatterns;

/**
 * COUNTEREXAMPLE - do not copy. The Week 5 Liskov violation.
 *
 * <p>It looks harmless: a level that only takes motorcycles. But the base class
 * promised "admits a vehicle if there is room", and this subclass refuses even
 * when there is room. Any code holding an OpenParkingLevel now has to know which
 * kind it really has - which is exactly what polymorphism was supposed to
 * remove.
 *
 * <p>The formal statement: a subclass may WEAKEN a precondition but never
 * STRENGTHEN it. "there is room" became "there is room AND it is a motorcycle".
 */
public final class MotorcycleOnlyLevel extends OpenParkingLevel {

    /**
     * Creates a motorcycle-only level.
     *
     * @param capacity total bays
     */
    public MotorcycleOnlyLevel(int capacity) {
        super(capacity);
    }

    @Override
    public boolean tryAdmit(String vehicleKind) {
        // The extra condition the base class never mentioned.
        if (!"Motorcycle".equalsIgnoreCase(vehicleKind)) {
            return false;
        }
        return super.tryAdmit(vehicleKind);
    }
}
