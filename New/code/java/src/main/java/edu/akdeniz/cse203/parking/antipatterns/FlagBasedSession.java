package edu.akdeniz.cse203.parking.antipatterns;

/**
 * COUNTEREXAMPLE - do not copy. The Week 9 "before" picture: a lifecycle
 * tracked with boolean flags.
 *
 * <p>Three booleans give eight combinations. Only four of them are legal, and
 * nothing in the type stops the other four from existing. Every method has to
 * re-derive "what state am I in?" from the flags, and every new rule adds
 * another condition to every method.
 *
 * <p>The tell: {@code hasExited && !hasPaid} is representable, and it means a
 * car left without paying.
 */
public final class FlagBasedSession {

    private boolean isParked = true;
    private boolean hasPaid;
    private boolean hasExited;

    /** Returns whether the driver has paid. */
    public boolean hasPaid() {
        return hasPaid;
    }

    /** Returns whether the vehicle has left. */
    public boolean hasExited() {
        return hasExited;
    }

    /** Takes payment, if the tangle of conditions allows it. */
    public void pay() {
        if (!isParked || hasExited) {
            throw new IllegalStateException("Cannot pay now.");
        }
        hasPaid = true;
    }

    /** Opens the barrier, if the tangle of conditions allows it. */
    public void exit() {
        if (!hasPaid || hasExited) {
            throw new IllegalStateException("Cannot exit now.");
        }
        hasExited = true;
        isParked = false;
    }

    /**
     * Forces the illegal combination, to prove the type permits it.
     *
     * <p>A real system would reach this state through a bug, not a method. It
     * is a method here only so a test can demonstrate that the state is
     * reachable.
     */
    public void corruptViaBug() {
        hasExited = true;
        hasPaid = false;
    }
}
