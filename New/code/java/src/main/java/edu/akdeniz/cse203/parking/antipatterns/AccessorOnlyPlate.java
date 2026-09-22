package edu.akdeniz.cse203.parking.antipatterns;

/**
 * COUNTEREXAMPLE - do not copy. A private field wrapped in a getter and a
 * setter, which students often believe is encapsulation.
 *
 * <p>Compare with LicensePlate in edu.akdeniz.cse203.parking. The field here
 * is private and the accessors are public, so it looks encapsulated - but no
 * rule is protected, so a caller can still store a blank plate. Only the
 * syntax changed.
 */
public final class AccessorOnlyPlate {

    private String plate = "";

    /** Returns the stored plate. */
    public String getPlate() {
        return plate;
    }

    /**
     * Stores any string at all, including a blank one.
     *
     * @param value whatever the caller passes, unchecked
     */
    public void setPlate(String value) {
        plate = value;
    }
}
