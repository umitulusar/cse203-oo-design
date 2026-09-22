namespace Parking.Domain;

/// <summary>The wired-up parts of a running car park.</summary>
/// <param name="Sessions">Tracks who is parked.</param>
/// <param name="Tariffs">What the car park charges today.</param>
/// <param name="Terminal">The machine drivers pay at.</param>
public sealed record CarParkServices(
    SessionRegistry Sessions,
    TariffBook Tariffs,
    ExitTerminal Terminal);

/// <summary>
/// The composition root: the one place that knows every concrete type.
/// </summary>
/// <remarks>
/// Week 6. Dependency injection has to bottom out somewhere — something must
/// eventually say <c>new SystemClock()</c>. The trick is to confine that
/// knowledge to a single place at the edge of the program, so the rest of the
/// code depends only on abstractions.
/// <para>
/// A DI container does exactly this job for you. Doing it by hand once, here, is
/// how you understand what the container is doing.
/// </para>
/// </remarks>
public static class CarPark
{
    /// <summary>Builds a working car park from concrete parts.</summary>
    public static CarParkServices Build(IClock clock, IReceiptSender receipts)
    {
        ArgumentNullException.ThrowIfNull(clock);
        ArgumentNullException.ThrowIfNull(receipts);

        var hourly = new HourlyTariff(Money.Lira(20m));
        var tariffs = new TariffBook([
            hourly,
            new DailyCapTariff(hourly, Money.Lira(120m)),
            new FreeTariff("Staff"),
        ]);

        var sessions = new SessionRegistry(clock);
        return new CarParkServices(sessions, tariffs, new ExitTerminal(sessions, tariffs, receipts));
    }
}
