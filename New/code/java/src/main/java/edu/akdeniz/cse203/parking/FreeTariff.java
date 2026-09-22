package edu.akdeniz.cse203.parking;

import java.time.Duration;

/**
 * Charges nothing. Used for staff, residents and open days.
 *
 * <p>The cheapest possible strategy, and a useful one: without it, "is this
 * driver exempt?" would become an if-statement in the code that charges people.
 */
public final class FreeTariff implements Tariff {

    private final String name;

    /**
     * Creates a free tariff under the given name.
     *
     * @param name the name shown on the receipt
     */
    public FreeTariff(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Tariff name must not be blank.");
        }
        this.name = name;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public Money priceFor(Duration stay) {
        return Money.ZERO;
    }
}
