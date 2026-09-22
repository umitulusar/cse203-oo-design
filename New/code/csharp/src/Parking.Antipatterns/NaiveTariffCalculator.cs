namespace Parking.Antipatterns;

/// <summary>Which tariff to apply. A tag, carried as data.</summary>
public enum TariffKind
{
    /// <summary>Charge for every started hour.</summary>
    Hourly,

    /// <summary>Charge hourly, capped per day.</summary>
    DailyCap,

    /// <summary>Charge nothing.</summary>
    Staff,
}

/// <summary>
/// COUNTEREXAMPLE — do not copy. The Week 4 "before" picture: pricing without
/// the Strategy pattern.
/// </summary>
/// <remarks>
/// Every new tariff reopens this switch. Worse, the rates are baked into the
/// method, so changing a price is a code change, and the daily cap silently
/// duplicates the hourly rule. This is the Open-Closed Principle being violated
/// in the smallest space that still looks reasonable.
/// </remarks>
public static class NaiveTariffCalculator
{
    /// <summary>Prices a stay under the given kind of tariff.</summary>
    /// <exception cref="NotSupportedException">A kind nobody added a case for.</exception>
    public static decimal Price(TariffKind kind, TimeSpan stay)
    {
        var hours = (decimal)Math.Ceiling(stay.TotalHours);

        switch (kind)
        {
            case TariffKind.Hourly:
                return hours * 20m;

            case TariffKind.DailyCap:
                // The hourly rule again, copied. Change one and you must remember the other.
                var days = (decimal)Math.Max(1, Math.Ceiling(stay.TotalDays));
                return Math.Min(hours * 20m, days * 120m);

            case TariffKind.Staff:
                return 0m;

            default:
                throw new NotSupportedException($"Unknown tariff: {kind}");
        }
    }
}
