package edu.akdeniz.cse203.parking;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * An amount of money in Turkish lira.
 *
 * <p>Week 3: immutability by default. Every operation returns a NEW Money rather
 * than changing this one. {@link BigDecimal} is used rather than {@code double}
 * because money must not accumulate binary rounding error.
 *
 * <p>The compact constructor normalises the scale to two places. Without that,
 * {@code new Money(new BigDecimal("20.0"))} and {@code new Money(new
 * BigDecimal("20.00"))} would not be equal, because BigDecimal equality is
 * sensitive to scale.
 *
 * @param amount the amount, never negative
 */
public record Money(BigDecimal amount) {

    /** Nothing to pay. */
    public static final Money ZERO = new Money(BigDecimal.ZERO);

    /**
     * Validates and normalises the amount.
     *
     * @throws IllegalArgumentException if the amount is negative
     */
    public Money {
        Objects.requireNonNull(amount, "amount");
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("Money must not be negative: " + amount);
        }
        amount = amount.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Creates an amount in lira.
     *
     * @param amount the amount, for example "12.50"
     * @return the money
     */
    public static Money lira(String amount) {
        return new Money(new BigDecimal(amount));
    }

    /**
     * Returns the sum of this amount and another.
     *
     * @param other the amount to add
     * @return a new Money
     */
    public Money plus(Money other) {
        return new Money(amount.add(other.amount()));
    }

    /**
     * Returns this amount multiplied by a non-negative factor.
     *
     * @param factor the multiplier
     * @return a new Money
     */
    public Money times(long factor) {
        if (factor < 0) {
            throw new IllegalArgumentException("Factor must not be negative: " + factor);
        }
        return new Money(amount.multiply(BigDecimal.valueOf(factor)));
    }

    /**
     * Returns the smaller of two amounts.
     *
     * @param left  one amount
     * @param right the other amount
     * @return whichever is smaller
     */
    public static Money min(Money left, Money right) {
        return left.amount().compareTo(right.amount()) <= 0 ? left : right;
    }

    @Override
    public String toString() {
        return amount + " TL";
    }
}
