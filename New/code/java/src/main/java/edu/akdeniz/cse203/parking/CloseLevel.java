package edu.akdeniz.cse203.parking;

import java.util.Objects;
import java.util.Set;

/** Closes a level for maintenance, and reopens it on undo. */
public final class CloseLevel implements OperatorCommand {

    private final Set<String> closedLevels;
    private final String level;
    private boolean wasAlreadyClosed;

    /**
     * Targets a level in the shared set of closures.
     *
     * @param closedLevels the shared set this command adds to
     * @param level        the level to close
     */
    public CloseLevel(Set<String> closedLevels, String level) {
        this.closedLevels = Objects.requireNonNull(closedLevels, "closedLevels");
        if (level == null || level.isBlank()) {
            throw new IllegalArgumentException("Level must not be blank.");
        }
        this.level = level;
    }

    @Override
    public String description() {
        return "Close level " + level;
    }

    @Override
    public void execute() {
        wasAlreadyClosed = !closedLevels.add(level);
    }

    @Override
    public void undo() {
        if (!wasAlreadyClosed) {
            closedLevels.remove(level);
        }
    }
}
