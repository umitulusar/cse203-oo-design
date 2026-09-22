package edu.akdeniz.cse203.parking.antipatterns;

import java.math.BigDecimal;
import java.time.Duration;

/**
 * COUNTEREXAMPLE - do not copy. The Week 4 "before" picture: pricing without the
 * Strategy pattern.
 *
 * <p>Every new tariff reopens this switch. Worse, the rates are baked into the
 * method, so changing a price is a code change, and the daily cap silently
 * duplicates the hourly rule. This is the Open-Closed Principle being violated
 * in the smallest space that still looks reasonable.
 */
public final class NaiveTariffCalculator {

    private NaiveTariffCalculator() {
    }

    /**
     * Prices a stay under the given kind of tariff.
     *
     * @param kind which tariff to apply
     * @param stay how long the vehicle was parked
     * @return the amount owed
     */
    public static BigDecimal price(TariffKind kind, Duration stay) {
        var hours = BigDecimal.valueOf((stay.toMinutes() + 59) / 60);

        return switch (kind) {
            case HOURLY -> hours.multiply(BigDecimal.valueOf(20));
            case DAILY_CAP -> {
                // The hourly rule again, copied. Change one and you must remember the other.
                var days = BigDecimal.valueOf(Math.max(1, (stay.toMinutes() + 1439) / 1440));
                yield hours.multiply(BigDecimal.valueOf(20))
                        .min(days.multiply(BigDecimal.valueOf(120)));
            }
            case STAFF -> BigDecimal.ZERO;
        };
    }
}
