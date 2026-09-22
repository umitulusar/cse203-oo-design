package edu.akdeniz.cse203.parking;

/** A barrier that can be open or closed. The receiver in the Command pattern. */
public final class Barrier {

    private boolean open;

    /** Returns whether the barrier is currently raised. */
    public boolean isOpen() {
        return open;
    }

    /** Raises the barrier. */
    public void open() {
        open = true;
    }

    /** Lowers the barrier. */
    public void close() {
        open = false;
    }
}
