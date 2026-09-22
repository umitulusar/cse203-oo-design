package edu.akdeniz.cse203.parking;

import java.time.Duration;
import java.util.Objects;

/**
 * Charges by the hour, but never more than a daily maximum.
 *
 * <p>Note what this class does NOT do: it does not reimplement hourly pricing.
 * It is given an inner tariff and caps whatever that produces. A strategy may be
 * built out of other strategies.
 */
public final class DailyCapTariff implements Tariff {

    private final Tariff inner;
    private final Money dailyCap;

    /**
     * Wraps an inner tariff with a per-day ceiling.
     *
     * @param inner    the tariff to cap
     * @param dailyCap the most that may be charged per started day
     */
    public DailyCapTariff(Tariff inner, Money dailyCap) {
        this.inner = Objects.requireNonNull(inner, "inner");
        this.dailyCap = Objects.requireNonNull(dailyCap, "dailyCap");
    }

    /**
     * Returns a stable identifier, used as the key in a {@link TariffBook}.
     *
     * <p>Deliberately NOT built out of the price. A name that is looked up must
     * not change when a rate changes, and must not depend on how a machine
     * formats numbers. Use {@link #description()} for anything a human reads.
     */
    @Override
    public String name() {
        return "DailyCap";
    }

    /**
     * Returns the human-readable explanation, for signage and receipts.
     *
     * @return a description of the capping rule
     */
    public String description() {
        return inner.name() + " capped at " + dailyCap + "/day";
    }

    @Override
    public Money priceFor(Duration stay) {
        var days = Math.max(1, (stay.toMinutes() + 1439) / 1440);
        return Money.min(inner.priceFor(stay), dailyCap.times(days));
    }
}
