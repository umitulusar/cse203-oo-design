package edu.akdeniz.cse203.parking;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Objects;

/**
 * The officer's console: runs commands and can take them back.
 *
 * <p>Week 10. This is the Invoker, and like TariffBook in Week 4 it names no
 * concrete command. It holds a history, which is the thing you get for free
 * once an action is an object: you can keep it, log it, replay it, or reverse
 * it.
 *
 * <p>Try to build this with lambdas and you will find you can store the doing
 * but not the undoing.
 */
public final class OperatorConsole {

    private final Deque<OperatorCommand> history = new ArrayDeque<>();

    /** Returns what has been done, oldest first. */
    public List<String> history() {
        var descriptions = new ArrayList<String>(history.size());
        history.descendingIterator().forEachRemaining(c -> descriptions.add(c.description()));
        return descriptions;
    }

    /** Returns whether there is anything to undo. */
    public boolean canUndo() {
        return !history.isEmpty();
    }

    /**
     * Runs a command and records it.
     *
     * @param command the command to run
     */
    public void run(OperatorCommand command) {
        Objects.requireNonNull(command, "command");
        command.execute();
        history.push(command);
    }

    /**
     * Reverses the most recent command.
     *
     * @throws IllegalStateException if nothing has been done yet
     */
    public void undo() {
        if (history.isEmpty()) {
            throw new IllegalStateException("Nothing to undo.");
        }
        history.pop().undo();
    }
}
