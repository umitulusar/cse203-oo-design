package edu.akdeniz.cse203.parking;

import java.time.Clock;
import java.util.Objects;

/**
 * The composition root: the one place that knows every concrete type.
 *
 * <p>Week 6. Dependency injection has to bottom out somewhere - something must
 * eventually say {@code Clock.systemDefaultZone()}. The trick is to confine
 * that knowledge to a single place at the edge of the program, so the rest of
 * the code depends only on abstractions.
 *
 * <p>A DI container does exactly this job for you. Doing it by hand once, here,
 * is how you understand what the container is doing.
 */
public final class CarPark {

    private CarPark() {
    }

    /**
     * Builds a working car park from concrete parts.
     *
     * @param clock    the time source
     * @param receipts how a receipt reaches the driver
     * @return the wired-up services
     */
    public static CarParkServices build(Clock clock, ReceiptSender receipts) {
        Objects.requireNonNull(clock, "clock");
        Objects.requireNonNull(receipts, "receipts");

        var hourly = new HourlyTariff(Money.lira("20"));
        var tariffs = TariffBook.of(
                hourly,
                new DailyCapTariff(hourly, Money.lira("120")),
                new FreeTariff("Staff"));

        var sessions = new SessionRegistry(clock);
        return new CarParkServices(sessions, tariffs, new ExitTerminal(sessions, tariffs, receipts));
    }
}
