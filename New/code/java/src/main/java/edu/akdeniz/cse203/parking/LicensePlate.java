package edu.akdeniz.cse203.parking;

import java.util.Locale;

/**
 * A validated licence plate.
 *
 * <p>The invariant is checked once, in the compact constructor, so no other class
 * ever has to ask "is this plate valid?". That is encapsulation doing real work:
 * the rule lives with the data it constrains.
 *
 * <p>A {@code record} gives us the accessor, {@code equals}, {@code hashCode} and
 * a constructor for free. The compact constructor below can still validate and
 * normalise before the field is assigned.
 */
public record LicensePlate(String value) {

    /**
     * Validates and normalises the plate text.
     *
     * @throws IllegalArgumentException if the plate is null, empty or blank
     */
    public LicensePlate {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Licence plate must not be blank.");
        }
        value = value.trim().toUpperCase(Locale.ROOT);
    }

    @Override
    public String toString() {
        return value;
    }
}
