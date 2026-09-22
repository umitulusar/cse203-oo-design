package edu.akdeniz.cse203.parking.antipatterns;

/**
 * COUNTEREXAMPLE - do not copy. A subclass that forgets to override
 * spacesRequired() - and compiles anyway, silently claiming one bay instead
 * of two.
 *
 * <p>This is the exact mistake {@code abstract} makes impossible in Minibus:
 * there, forgetting to override spacesRequired() is a compile error, not a
 * wrong answer nobody notices.
 */
public final class ForgottenMinibus extends DefaultAnsweringVehicle {

    // No override here. That is the point.
}
