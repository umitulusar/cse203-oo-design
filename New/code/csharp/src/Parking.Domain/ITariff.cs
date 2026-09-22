namespace Parking.Domain;

/// <summary>
/// Works out what a stay costs.
/// </summary>
/// <remarks>
/// Week 4: this interface IS the Strategy pattern. Pricing is the thing that
/// varies in this system - marketing invents a new tariff every term - so it is
/// the thing we encapsulate behind a stable interface. Everything that charges a
/// driver depends on this and never on a particular tariff.
/// </remarks>
public interface ITariff
{
    /// <summary>The name shown on the receipt.</summary>
    string Name { get; }

    /// <summary>What a stay of the given length costs.</summary>
    Money PriceFor(TimeSpan stay);
}
