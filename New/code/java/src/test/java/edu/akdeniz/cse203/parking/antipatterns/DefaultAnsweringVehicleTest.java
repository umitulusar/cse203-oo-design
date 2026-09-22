package edu.akdeniz.cse203.parking.antipatterns;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * This test asserts that the counterexample really does have the weakness the
 * Week 1 lecture claims: a default implementation lets a subclass forget to
 * override it and still compile.
 */
class DefaultAnsweringVehicleTest {

    @Test
    @DisplayName("a forgotten override compiles and silently reports the wrong answer")
    void forgottenOverrideIsSilentlyWrong() {
        var minibus = new ForgottenMinibus();

        // A real minibus needs two bays. Nobody told this one.
        assertEquals(1, minibus.spacesRequired());
    }
}
