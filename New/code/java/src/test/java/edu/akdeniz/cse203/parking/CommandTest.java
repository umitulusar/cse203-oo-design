package edu.akdeniz.cse203.parking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Week 10: Command, and why a lambda cannot do this job. */
class CommandTest {

    @Test
    @DisplayName("running a command does the thing and records it")
    void runningCommandDoesTheThingAndRecordsIt() {
        var barrier = new Barrier();
        var console = new OperatorConsole();

        console.run(new OpenBarrier(barrier));

        assertTrue(barrier.isOpen());
        assertEquals(List.of("Open barrier"), console.history());
    }

    @Test
    @DisplayName("undo puts the world back")
    void undoPutsTheWorldBack() {
        var barrier = new Barrier();
        var console = new OperatorConsole();
        console.run(new OpenBarrier(barrier));

        console.undo();

        assertFalse(barrier.isOpen());
        assertFalse(console.canUndo());
    }

    @Test
    @DisplayName("undo restores the previous state, not an assumed one")
    void undoRestoresPreviousState() {
        var barrier = new Barrier();
        barrier.open();                       // already open before we start
        var console = new OperatorConsole();

        console.run(new OpenBarrier(barrier));
        console.undo();

        // Naive undo would close it. Correct undo restores what was there.
        assertTrue(barrier.isOpen());
    }

    @Test
    @DisplayName("commands undo in reverse order")
    void commandsUndoInReverseOrder() {
        Set<String> closed = new HashSet<>();
        var console = new OperatorConsole();

        console.run(new CloseLevel(closed, "L1"));
        console.run(new CloseLevel(closed, "L2"));

        console.undo();

        assertEquals(Set.of("L1"), closed);
    }

    @Test
    @DisplayName("closing an already-closed level undoes to still closed")
    void closingAlreadyClosedLevelStaysClosed() {
        Set<String> closed = new HashSet<>(Set.of("L1"));
        var console = new OperatorConsole();

        console.run(new CloseLevel(closed, "L1"));
        console.undo();

        assertTrue(closed.contains("L1"), "we did not close it, so undo must not open it");
    }

    @Test
    @DisplayName("undoing nothing is an error, not a silent no-op")
    void undoingNothingIsAnError() {
        assertThrows(IllegalStateException.class, () -> new OperatorConsole().undo());
    }

    @Test
    @DisplayName("the history is an audit log you get for free")
    void historyIsAnAuditLog() {
        var barrier = new Barrier();
        Set<String> closed = new HashSet<>();
        var console = new OperatorConsole();

        console.run(new OpenBarrier(barrier));
        console.run(new CloseLevel(closed, "L3"));

        assertEquals(List.of("Open barrier", "Close level L3"), console.history());
    }
}
