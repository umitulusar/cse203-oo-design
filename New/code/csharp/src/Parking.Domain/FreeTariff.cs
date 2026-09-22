namespace Parking.Domain;

/// <summary>Charges nothing. Used for staff, residents and open days.</summary>
/// <remarks>
/// The cheapest possible strategy, and a useful one: without it, "is this driver
/// exempt?" would become an if-statement in the code that charges people.
/// </remarks>
public sealed class FreeTariff : ITariff
{
    /// <summary>Creates a free tariff under the given name.</summary>
    public FreeTariff(string name)
    {
        ArgumentException.ThrowIfNullOrWhiteSpace(name);
        Name = name;
    }

    /// <inheritdoc />
    public string Name { get; }

    /// <inheritdoc />
    public Money PriceFor(TimeSpan stay) => Money.Zero;
}
