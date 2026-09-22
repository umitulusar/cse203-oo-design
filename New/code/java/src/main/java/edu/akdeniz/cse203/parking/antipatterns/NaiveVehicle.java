package edu.akdeniz.cse203.parking.antipatterns;

/**
 * COUNTEREXAMPLE - do not copy. The Week 1 "before" picture.
 *
 * <p>Two things are wrong here, and both are invisible until something breaks:
 * the plate is a public field with no rule attached, so any caller may set it to
 * anything; and the type is carried as data ({@code kind}) rather than as
 * behaviour, which forces every caller to switch on it.
 */
public final class NaiveVehicle {

    /** The plate. Public, mutable, unvalidated - anyone may write nonsense here. */
    public String plate = "";

    /** The kind tag that callers are forced to interrogate. */
    public VehicleKind kind = VehicleKind.CAR;
}
