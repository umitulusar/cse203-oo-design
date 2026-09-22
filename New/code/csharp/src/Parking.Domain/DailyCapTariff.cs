namespace Parking.Domain;

/// <summary>
/// Charges by the hour, but never more than a daily maximum.
/// </summary>
/// <remarks>
/// Note what this class does NOT do: it does not reimplement hourly pricing. It
/// is given an inner tariff and caps whatever that produces. A strategy may be
/// built out of other strategies.
/// </remarks>
public sealed class DailyCapTariff : ITariff
{
    private readonly ITariff _inner;
    private readonly Money _dailyCap;

    /// <summary>Wraps an inner tariff with a per-day ceiling.</summary>
    public DailyCapTariff(ITariff inner, Money dailyCap)
    {
        ArgumentNullException.ThrowIfNull(inner);
        ArgumentNullException.ThrowIfNull(dailyCap);
        _inner = inner;
        _dailyCap = dailyCap;
    }

    /// <summary>A stable identifier, used as the key in a <see cref="TariffBook"/>.</summary>
    /// <remarks>
    /// Deliberately NOT built out of the price. A name that is looked up must not
    /// change when a rate changes, and must not depend on how a machine formats
    /// numbers. Use <see cref="Description"/> for anything a human reads.
    /// </remarks>
    public string Name => "DailyCap";

    /// <summary>The human-readable explanation, for signage and receipts.</summary>
    public string Description => $"{_inner.Name} capped at {_dailyCap}/day";

    /// <inheritdoc />
    public Money PriceFor(TimeSpan stay)
    {
        var days = Math.Max(1, Math.Ceiling(stay.TotalDays));
        var ceiling = _dailyCap.Times((decimal)days);
        return Money.Min(_inner.PriceFor(stay), ceiling);
    }
}
