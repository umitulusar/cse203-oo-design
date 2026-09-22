namespace Parking.Domain;

/// <summary>
/// An amount of money in Turkish lira.
/// </summary>
/// <remarks>
/// Week 3: immutability by default. Every operation returns a NEW Money rather
/// than changing this one, so an amount can be shared without anyone worrying
/// that someone else will alter it. A decimal is used rather than a double
/// because money must not accumulate binary rounding error.
/// </remarks>
public sealed record Money
{
    private Money(decimal amount) => Amount = amount;

    /// <summary>The amount, never negative.</summary>
    public decimal Amount { get; }

    /// <summary>Nothing to pay.</summary>
    public static Money Zero { get; } = new(0m);

    /// <summary>Creates an amount in lira.</summary>
    /// <exception cref="ArgumentOutOfRangeException">The amount is negative.</exception>
    public static Money Lira(decimal amount)
    {
        ArgumentOutOfRangeException.ThrowIfNegative(amount);
        return new Money(decimal.Round(amount, 2, MidpointRounding.AwayFromZero));
    }

    /// <summary>Returns the sum of this amount and another.</summary>
    public Money Plus(Money other)
    {
        ArgumentNullException.ThrowIfNull(other);
        return new Money(Amount + other.Amount);
    }

    /// <summary>Returns this amount multiplied by a non-negative factor.</summary>
    public Money Times(decimal factor)
    {
        ArgumentOutOfRangeException.ThrowIfNegative(factor);
        return Lira(Amount * factor);
    }

    /// <summary>Returns the smaller of two amounts.</summary>
    public static Money Min(Money left, Money right)
    {
        ArgumentNullException.ThrowIfNull(left);
        ArgumentNullException.ThrowIfNull(right);
        return left.Amount <= right.Amount ? left : right;
    }

    /// <summary>Formats the amount for display.</summary>
    /// <remarks>
    /// Invariant culture on purpose. A machine in a Turkish locale would
    /// otherwise render 120.00 as "120,00", and any code that used this string
    /// as a key or wrote it to a file would behave differently on different
    /// machines. Display formatting belongs to the UI, not to a domain type.
    /// </remarks>
    public override string ToString() =>
        Amount.ToString("0.00", System.Globalization.CultureInfo.InvariantCulture) + " TL";
}
