package edu.akdeniz.cse203.parking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LicensePlateTest {

    @Test
    @DisplayName("normalises case and surrounding whitespace")
    void normalisesCaseAndWhitespace() {
        var plate = new LicensePlate("  07 abc 123 ");

        assertEquals("07 ABC 123", plate.value());
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "   "})
    @DisplayName("rejects a blank plate")
    void rejectsBlankPlate(String candidate) {
        assertThrows(IllegalArgumentException.class, () -> new LicensePlate(candidate));
    }

    @Test
    @DisplayName("two plates with the same text are equal")
    void valueEquality() {
        // Records give us value equality for free - no equals() to write.
        assertEquals(new LicensePlate("07ABC123"), new LicensePlate("07abc123"));
    }
}
