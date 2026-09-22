namespace Parking.Domain;

/// <summary>
/// A tariff built from a function instead of a class.
/// </summary>
/// <remarks>
/// Week 4, the modern half of Strategy. A strategy is really just one method, so
/// a lambda can be one - no class needed. Use this for a rule that is short and
/// used in one place; write a class when the rule needs a name, a constructor
/// argument, or its own tests.
/// </remarks>
public sealed class DelegateTariff : ITariff
{
    private readonly Func<TimeSpan, Money> _price;

    /// <summary>Creates a tariff from a name and a pricing function.</summary>
    public DelegateTariff(string name, Func<TimeSpan, Money> price)
    {
        ArgumentException.ThrowIfNullOrWhiteSpace(name);
        ArgumentNullException.ThrowIfNull(price);
        Name = name;
        _price = price;
    }

    /// <inheritdoc />
    public string Name { get; }

    /// <inheritdoc />
    public Money PriceFor(TimeSpan stay) => _price(stay);
}
