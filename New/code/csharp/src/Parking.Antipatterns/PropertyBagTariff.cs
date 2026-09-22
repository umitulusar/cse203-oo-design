namespace Parking.Antipatterns;

/// <summary>
/// COUNTEREXAMPLE — do not copy. A tariff described by an untyped property bag.
/// </summary>
/// <remarks>
/// This is the design the 2006-era textbook arrives at, and the previous version
/// of this course presented it as the goal. It is genuinely flexible: a new field
/// needs no recompile. It also throws away every guarantee the compiler was
/// giving you — a mistyped key, a value of the wrong type, and a missing entry
/// are all legal, and all found at runtime by a customer.
/// </remarks>
public sealed class PropertyBagTariff
{
    private readonly Dictionary<string, object> _spec = [];

    /// <summary>Sets a property. Any name, any value, no checking.</summary>
    public void Set(string key, object value) => _spec[key] = value;

    /// <summary>Reads a property, casting blindly.</summary>
    /// <exception cref="KeyNotFoundException">Nobody set that key.</exception>
    /// <exception cref="InvalidCastException">It was set, but to another type.</exception>
    public T Get<T>(string key) => (T)_spec[key];

    /// <summary>Prices a stay from whatever happens to be in the bag.</summary>
    public decimal Price(TimeSpan stay)
    {
        var hours = (decimal)Math.Ceiling(stay.TotalHours);
        return hours * Get<decimal>("perHour");
    }
}
