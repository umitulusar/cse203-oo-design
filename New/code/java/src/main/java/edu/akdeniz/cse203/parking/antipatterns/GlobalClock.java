package edu.akdeniz.cse203.parking.antipatterns;

import java.time.Duration;
import java.time.Instant;

/**
 * COUNTEREXAMPLE - do not copy. The Week 7 Singleton.
 *
 * <p>It solves a real problem - one clock, reachable from anywhere - and creates
 * three worse ones.
 *
 * <ol>
 *   <li>It is a hidden dependency: a class that calls {@code GlobalClock.instance()}
 *       says nothing about it in its constructor, so you cannot tell what it needs.</li>
 *   <li>It is global mutable state: one test that changes it changes every other
 *       test, and the order they run in starts to matter.</li>
 *   <li>It cannot be substituted: there is no seam to put a fake in.</li>
 * </ol>
 *
 * <p>Compare with {@link java.time.Clock}, which is the same idea without any of
 * the three.
 */
public final class GlobalClock {

    private static GlobalClock instance;

    private Duration offset = Duration.ZERO;

    private GlobalClock() {
    }

    /**
     * Returns the one and only instance.
     *
     * @return the singleton
     */
    public static synchronized GlobalClock instance() {
        if (instance == null) {
            instance = new GlobalClock();
        }
        return instance;
    }

    /**
     * Sets an offset applied to every reading. Anyone may call this.
     *
     * @param offset how far from the epoch to report
     */
    public void setOffset(Duration offset) {
        this.offset = offset;
    }

    /**
     * Returns the current moment, according to whoever last set the offset.
     *
     * @return the reported time
     */
    public Instant now() {
        return Instant.EPOCH.plus(offset);
    }

    /**
     * Resets the singleton, which real singletons cannot do.
     *
     * <p>This only exists so the Week 7 tests can run in any order. Needing it at
     * all is the clearest evidence of the problem.
     */
    public static synchronized void resetForTests() {
        instance = null;
    }
}
