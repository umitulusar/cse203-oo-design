namespace Parking.Domain;

/// <summary>Charges a flat rate for every started hour.</summary>
public sealed class HourlyTariff : ITariff
{
    private readonly Money _perHour;

    /// <summary>Creates an hourly tariff at the given rate.</summary>
    public HourlyTariff(Money perHour)
    {
        ArgumentNullException.ThrowIfNull(perHour);
        _perHour = perHour;
    }

    /// <inheritdoc />
    public string Name => "Hourly";

    /// <inheritdoc />
    public Money PriceFor(TimeSpan stay)
    {
        var startedHours = Math.Ceiling(stay.TotalHours);
        return startedHours <= 0 ? Money.Zero : _perHour.Times((decimal)startedHours);
    }
}
