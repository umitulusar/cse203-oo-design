package edu.akdeniz.cse203.parking;

/**
 * Holds a session's current state and forwards requests to it.
 *
 * <p>Week 9. This is the Context in the State pattern, and notice how little it
 * does: it keeps a reference and replaces it with whatever the state returns.
 * There is not one {@code if} in this class.
 *
 * <p>Compare with FlagBasedSession in the antipatterns package, where every
 * method begins by re-deriving the state from three booleans.
 */
public final class SessionLifecycle {

    private SessionState state = new SessionState.Parked();

    /** Returns the current state. */
    public SessionState state() {
        return state;
    }

    /** Returns the current state's name, for signage and logs. */
    public String stateName() {
        return state.name();
    }

    /**
     * Takes payment, moving to whatever state follows.
     *
     * @param amount what was paid
     */
    public void pay(Money amount) {
        state = state.pay(amount);
    }

    /** Opens the barrier, moving to whatever state follows. */
    public void exit() {
        state = state.exit();
    }
}
