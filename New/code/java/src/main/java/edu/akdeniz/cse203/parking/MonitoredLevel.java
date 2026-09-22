package edu.akdeniz.cse203.parking;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * A parking level that announces occupancy changes to whoever is listening.
 *
 * <p>Week 8, Observer. This is the week the two languages genuinely part
 * company.
 *
 * <p>Java has no {@code event} keyword, so the listener list is an ordinary
 * field and you write {@code subscribe} and {@code unsubscribe} yourself. The
 * design is identical to the C# version; the plumbing is manual.
 *
 * <p>What Java gives you instead: {@link Consumer} means a subscriber is just a
 * lambda, with no interface to declare. What C# gives you: only the declaring
 * class can raise an {@code event}, enforced by the compiler. Here, nothing
 * stops another class calling {@code announce} if we made it public - so we do
 * not.
 *
 * <p>Do NOT use {@code java.util.Observable}. It has been deprecated since Java
 * 9: it is a class rather than an interface, so it uses up your one superclass,
 * and it is not serialisable or thread-safe in any useful way.
 */
public final class MonitoredLevel {

    private final List<Consumer<OccupancyChanged>> listeners = new ArrayList<>();
    private final ParkingLevel level;
    private final String name;

    /**
     * Wraps a level with change notifications.
     *
     * @param name  the level's name, used on signage
     * @param level the bays
     */
    public MonitoredLevel(String name, ParkingLevel level) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Level name must not be blank.");
        }
        this.name = name;
        this.level = Objects.requireNonNull(level, "level");
    }

    /**
     * Asks to be told when occupancy changes.
     *
     * @param listener what to run on each change
     */
    public void subscribe(Consumer<OccupancyChanged> listener) {
        listeners.add(Objects.requireNonNull(listener, "listener"));
    }

    /**
     * Asks to stop being told.
     *
     * @param listener the listener to remove
     */
    public void unsubscribe(Consumer<OccupancyChanged> listener) {
        listeners.remove(listener);
    }

    /** Returns the bays still free. */
    public int spacesFree() {
        return level.spacesFree();
    }

    /**
     * Admits a vehicle and, if it fits, announces the new occupancy.
     *
     * @param vehicle the arriving vehicle
     * @return {@code true} if admitted
     */
    public boolean tryAdmit(Vehicle vehicle) {
        if (!level.tryAdmit(vehicle)) {
            return false;
        }
        announce(new OccupancyChanged(name, level.spacesUsed(), level.capacity()));
        return true;
    }

    private void announce(OccupancyChanged change) {
        // Copy first: a listener is allowed to unsubscribe while being notified.
        for (var listener : List.copyOf(listeners)) {
            listener.accept(change);
        }
    }
}
