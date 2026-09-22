package edu.akdeniz.cse203.parking;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.akdeniz.cse203.parking.antipatterns.FlagBasedSession;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Week 9: the State pattern, and the flags it replaces. */
class StateTest {

    @Test
    @DisplayName("the happy path walks the three states")
    void happyPathWalksThreeStates() {
        var session = new SessionLifecycle();
        assertEquals("Parked", session.stateName());

        session.pay(Money.lira("60"));
        assertEquals("Paid", session.stateName());

        session.exit();
        assertEquals("Exited", session.stateName());
    }

    @Test
    @DisplayName("you cannot leave without paying")
    void cannotLeaveWithoutPaying() {
        var session = new SessionLifecycle();

        var error = assertThrows(IllegalStateException.class, session::exit);

        assertTrue(error.getMessage().contains("has not been paid"));
        assertEquals("Parked", session.stateName(), "a refused transition must not change state");
    }

    @Test
    @DisplayName("you cannot pay twice")
    void cannotPayTwice() {
        var session = new SessionLifecycle();
        session.pay(Money.lira("60"));

        assertThrows(IllegalStateException.class, () -> session.pay(Money.lira("60")));
    }

    @Test
    @DisplayName("nothing happens after exit")
    void nothingHappensAfterExit() {
        var session = new SessionLifecycle();
        session.pay(Money.lira("60"));
        session.exit();

        assertAll(
                () -> assertThrows(IllegalStateException.class, () -> session.pay(Money.lira("10"))),
                () -> assertThrows(IllegalStateException.class, session::exit));
    }

    @Test
    @DisplayName("the paid state carries what was paid")
    void paidStateCarriesWhatWasPaid() {
        var session = new SessionLifecycle();
        session.pay(Money.lira("60"));

        // The state is not a label - it holds the data that only makes sense here.
        assertEquals(Money.lira("60"), ((SessionState.Paid) session.state()).amount());
    }

    @Test
    @DisplayName("the flag version can represent leaving without paying")
    void flagVersionCanRepresentLeavingWithoutPaying() {
        var bad = new FlagBasedSession();

        bad.corruptViaBug();

        // Three booleans, eight combinations, four of them illegal - and the
        // type permits every one. This is what the State pattern removes.
        assertTrue(bad.hasExited());
        assertFalse(bad.hasPaid());
    }
}
