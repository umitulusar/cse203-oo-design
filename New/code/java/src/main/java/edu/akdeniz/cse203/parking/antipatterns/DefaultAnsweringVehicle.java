package edu.akdeniz.cse203.parking.antipatterns;

/**
 * COUNTEREXAMPLE - do not copy. The Week 1 "what if it were not abstract"
 * picture: a base class that answers a value itself, instead of leaving the
 * decision to its subclasses.
 *
 * <p>Compare with Vehicle in edu.akdeniz.cse203.parking, where
 * spacesRequired() has no body at all. Here it has a "sensible" default of 1
 * - and that default is exactly what lets ForgottenMinibus below compile with
 * a silently wrong answer.
 */
public abstract class DefaultAnsweringVehicle {

    /**
     * Returns how many bays this vehicle needs. Overridable, not required -
     * which is the problem.
     *
     * @return 1, unless a subclass says otherwise
     */
    public int spacesRequired() {
        return 1;
    }
}
