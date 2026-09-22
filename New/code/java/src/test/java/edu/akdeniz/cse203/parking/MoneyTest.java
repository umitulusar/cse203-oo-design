package edu.akdeniz.cse203.parking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MoneyTest {

    @Test
    @DisplayName("operations return a new amount and leave the original alone")
    void operationsReturnNewAmount() {
        var original = Money.lira("20");

        var sum = original.plus(Money.lira("5"));

        assertEquals(new BigDecimal("25.00"), sum.amount());
        assertEquals(new BigDecimal("20.00"), original.amount(), "immutability: the original must not change");
    }

    @Test
    @DisplayName("two amounts with the same value are equal")
    void valueEquality() {
        assertEquals(Money.lira("12.50"), Money.lira("12.50"));
    }

    @Test
    @DisplayName("rejects a negative amount")
    void rejectsNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> Money.lira("-1"));
    }

    @Test
    @DisplayName("rounds to two decimal places away from zero")
    void roundsToTwoDecimalPlaces() {
        assertEquals(new BigDecimal("1.01"), Money.lira("1.005").amount());
    }

    @Test
    @DisplayName("min picks the smaller amount")
    void minPicksSmallerAmount() {
        assertEquals(Money.lira("12"), Money.min(Money.lira("30"), Money.lira("12")));
    }
}
