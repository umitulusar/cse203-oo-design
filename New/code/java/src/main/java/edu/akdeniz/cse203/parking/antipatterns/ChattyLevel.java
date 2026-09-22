package edu.akdeniz.cse203.parking.antipatterns;

/**
 * COUNTEREXAMPLE - do not copy. The Week 8 "before" picture: a level that
 * notifies its observers by calling them directly.
 *
 * <p>It works. It is also the reason nobody can add a fourth thing that cares
 * about occupancy without editing this class - and the reason a test of
 * parking arithmetic has to construct a display and a logger it does not care
 * about.
 *
 * <p>Notice the shape: this is the Open-Closed Principle being violated again,
 * but along a different axis. In Week 4 it was a switch over tariffs; here it
 * is a list of hard-coded collaborators.
 */
public final class ChattyLevel {

    private final ConcreteDisplay display;
    private final ConcreteLogger logger;
    private final int capacity;
    private int used;

    /**
     * Creates a level that knows exactly who to tell.
     *
     * @param capacity total bays
     * @param display  the sign this level talks to directly
     * @param logger   the log this level talks to directly
     */
    public ChattyLevel(int capacity, ConcreteDisplay display, ConcreteLogger logger) {
        this.capacity = capacity;
        this.display = display;
        this.logger = logger;
    }

    /** Returns the bays still free. */
    public int spacesFree() {
        return capacity - used;
    }

    /**
     * Admits a vehicle, then tells everyone it was told to tell.
     *
     * @param spacesRequired how many bays the arriving vehicle needs
     * @return {@code true} if admitted
     */
    public boolean tryAdmit(int spacesRequired) {
        if (spacesRequired > spacesFree()) {
            return false;
        }

        used += spacesRequired;

        // Every new observer means editing this method.
        display.show("Spaces free: " + spacesFree());
        logger.write("admitted; free=" + spacesFree());

        return true;
    }
}
