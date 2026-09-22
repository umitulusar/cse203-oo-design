package edu.akdeniz.cse203.parking;

import java.util.Objects;

/** Opens a barrier, and closes it again on undo. */
public final class OpenBarrier implements OperatorCommand {

    private final Barrier barrier;
    private boolean wasOpen;

    /**
     * Targets a barrier.
     *
     * @param barrier the barrier this command operates on
     */
    public OpenBarrier(Barrier barrier) {
        this.barrier = Objects.requireNonNull(barrier, "barrier");
    }

    @Override
    public String description() {
        return "Open barrier";
    }

    @Override
    public void execute() {
        // Remember what we are undoing TO, not what we assume it was.
        wasOpen = barrier.isOpen();
        barrier.open();
    }

    @Override
    public void undo() {
        if (wasOpen) {
            barrier.open();
        } else {
            barrier.close();
        }
    }
}
