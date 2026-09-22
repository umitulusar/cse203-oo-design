package edu.akdeniz.cse203.parking;

import java.time.Duration;

/**
 * Works out what a stay costs.
 *
 * <p>Week 4: this interface IS the Strategy pattern. Pricing is the thing that
 * varies in this system - marketing invents a new tariff every term - so it is
 * the thing we encapsulate behind a stable interface. Everything that charges a
 * driver depends on this and never on a particular tariff.
 *
 * <p>It is a functional interface, so any tariff whose rule fits in one
 * expression can be written as a lambda instead of a class.
 */
@FunctionalInterface
public interface Tariff {

    /**
     * Returns what a stay of the given length costs.
     *
     * @param stay how long the vehicle was parked
     * @return the amount owed
     */
    Money priceFor(Duration stay);

    /**
     * Returns the name shown on the receipt.
     *
     * @return a display name; the default suits lambdas, classes override it
     */
    default String name() {
        return "Tariff";
    }

    /**
     * Gives a lambda a name, so it can be registered in a {@link TariffBook}.
     *
     * <p>This is the Java counterpart of the C# DelegateTariff class. Java needs
     * less machinery here: because Tariff has a single abstract method, a lambda
     * already IS a Tariff, and only the name has to be supplied.
     *
     * @param name the name shown on the receipt
     * @param rule the pricing rule
     * @return a named tariff
     */
    static Tariff named(String name, Tariff rule) {
        java.util.Objects.requireNonNull(name, "name");
        java.util.Objects.requireNonNull(rule, "rule");
        return new Tariff() {
            @Override
            public Money priceFor(Duration stay) {
                return rule.priceFor(stay);
            }

            @Override
            public String name() {
                return name;
            }
        };
    }
}
