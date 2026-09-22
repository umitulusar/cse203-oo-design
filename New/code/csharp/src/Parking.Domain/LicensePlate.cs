namespace Parking.Domain;

/// <summary>
/// A validated licence plate.
/// </summary>
/// <remarks>
/// The invariant is checked once, in the constructor, so no other class ever has
/// to ask "is this plate valid?". That is encapsulation doing real work: the rule
/// lives with the data it constrains.
/// </remarks>
public sealed record LicensePlate
{
    /// <summary>The normalised plate text, upper case and trimmed.</summary>
    public string Value { get; }

    /// <summary>Creates a plate, rejecting anything blank.</summary>
    /// <exception cref="ArgumentException">The plate is null, empty or whitespace.</exception>
    public LicensePlate(string value)
    {
        if (string.IsNullOrWhiteSpace(value))
        {
            throw new ArgumentException("Licence plate must not be blank.", nameof(value));
        }

        Value = value.Trim().ToUpperInvariant();
    }

    /// <inheritdoc />
    public override string ToString() => Value;
}
