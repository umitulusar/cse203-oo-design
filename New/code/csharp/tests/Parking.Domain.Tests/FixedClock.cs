using Parking.Domain;

namespace Parking.Domain.Tests;

/// <summary>
/// A clock a test can control. The reason IClock exists.
/// </summary>
internal sealed class FixedClock : IClock
{
    public FixedClock(DateTimeOffset now) => Now = now;

    public DateTimeOffset Now { get; private set; }

    /// <summary>Moves the clock forward.</summary>
    public void Advance(TimeSpan by) => Now += by;
}
