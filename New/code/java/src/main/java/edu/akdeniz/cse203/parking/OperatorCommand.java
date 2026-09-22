package edu.akdeniz.cse203.parking;

/**
 * Something a parking officer can do, packaged as an object.
 *
 * <p>Week 10, Command. In Week 4 a Strategy could collapse into a lambda because
 * it was one method. This cannot: a command needs to know how to undo itself,
 * and a lambda has one body, not two.
 *
 * <p>Note that this interface is deliberately NOT annotated
 * {@code @FunctionalInterface} - it has three abstract members and could not be.
 * That is the clearest signal in the language that a lambda will not do here.
 */
public interface OperatorCommand {

    /**
     * Returns what appears in the audit log and on the undo button.
     *
     * @return a short description
     */
    String description();

    /** Performs the action. */
    void execute();

    /** Reverses the action. */
    void undo();
}
