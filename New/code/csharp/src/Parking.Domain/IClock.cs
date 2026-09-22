namespace Parking.Domain;

/// <summary>
/// Tells the time.
/// </summary>
/// <remarks>
/// Week 3: the first interface in the course that exists for a reason other than
/// polymorphism. Code that calls DateTimeOffset.Now directly cannot be tested,
/// because a test cannot decide what "now" is. Depending on this interface
/// instead means a test can hand over a fixed clock and get the same answer every
/// time. In Week 6 this becomes the clearest example of dependency inversion.
/// </remarks>
public interface IClock
{
    /// <summary>The current moment.</summary>
    DateTimeOffset Now { get; }
}

/// <summary>The real clock, used everywhere except in tests.</summary>
public sealed class SystemClock : IClock
{
    /// <inheritdoc />
    public DateTimeOffset Now => DateTimeOffset.Now;
}
