package edu.akdeniz.cse203.parking;

import java.time.Duration;
import java.util.Objects;

/** Charges a flat rate for every started hour. */
public final class HourlyTariff implements Tariff {

    private final Money perHour;

    /**
     * Creates an hourly tariff at the given rate.
     *
     * @param perHour the rate for each started hour
     */
    public HourlyTariff(Money perHour) {
        this.perHour = Objects.requireNonNull(perHour, "perHour");
    }

    @Override
    public String name() {
        return "Hourly";
    }

    @Override
    public Money priceFor(Duration stay) {
        var startedHours = startedHours(stay);
        return startedHours <= 0 ? Money.ZERO : perHour.times(startedHours);
    }

    /**
     * Returns the number of started hours in a stay.
     *
     * @param stay the stay
     * @return whole hours, rounding any part-hour up
     */
    static long startedHours(Duration stay) {
        var minutes = stay.toMinutes();
        return (minutes + 59) / 60;
    }
}
