package edu.akdeniz.cse203.parking;

/**
 * What happened, sent to anyone who asked to be told.
 *
 * <p>Week 8. An event payload is a value object like any other: immutable, equal
 * by value. Subscribers receive the same instance, so if it were mutable one
 * subscriber could corrupt what the next one sees.
 *
 * @param levelName  which level changed
 * @param spacesUsed bays occupied after the change
 * @param capacity   total bays on the level
 */
public record OccupancyChanged(String levelName, int spacesUsed, int capacity) {

    /** Returns the bays still free after the change. */
    public int spacesFree() {
        return capacity - spacesUsed;
    }

    /** Returns whether the level has just filled up. */
    public boolean isFull() {
        return spacesFree() == 0;
    }
}
