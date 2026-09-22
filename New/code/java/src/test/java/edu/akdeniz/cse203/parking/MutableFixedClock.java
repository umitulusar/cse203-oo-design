package edu.akdeniz.cse203.parking;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;

/**
 * A clock a test can move forward. {@link Clock#fixed} is immutable, which is
 * fine for most tests - but proving that time passed BETWEEN two calls to the
 * same registry needs a clock that can actually advance.
 */
final class MutableFixedClock extends Clock {

    private final ZoneId zone;
    private Instant now;

    MutableFixedClock(Instant now) {
        this(now, ZoneOffset.UTC);
    }

    private MutableFixedClock(Instant now, ZoneId zone) {
        this.now = now;
        this.zone = zone;
    }

    /** Moves the clock forward. */
    void advance(Duration by) {
        now = now.plus(by);
    }

    @Override
    public ZoneId getZone() {
        return zone;
    }

    @Override
    public Clock withZone(ZoneId zone) {
        return new MutableFixedClock(now, zone);
    }

    @Override
    public Instant instant() {
        return now;
    }
}
