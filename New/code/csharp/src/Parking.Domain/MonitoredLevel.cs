namespace Parking.Domain;

/// <summary>
/// A parking level that announces occupancy changes to whoever is listening.
/// </summary>
/// <remarks>
/// Week 8, Observer. Compare with ChattyLevel in Parking.Antipatterns, which
/// calls its observers by name. This class does not know how many subscribers
/// there are, what they do, or whether there are any at all — and adding a
/// fourth one does not change a line of this file.
/// <para>
/// In C# the mechanism is a language feature: <c>event</c>. Only this class can
/// raise it; everyone else may only subscribe and unsubscribe. That restriction
/// is enforced by the compiler, and it is the main thing C# gives you here that
/// a plain listener list does not.
/// </para>
/// </remarks>
public sealed class MonitoredLevel
{
    private readonly ParkingLevel _level;

    /// <summary>Raised after occupancy changes.</summary>
    public event EventHandler<OccupancyChanged>? Changed;

    /// <summary>Wraps a level with change notifications.</summary>
    public MonitoredLevel(string name, ParkingLevel level)
    {
        ArgumentException.ThrowIfNullOrWhiteSpace(name);
        ArgumentNullException.ThrowIfNull(level);
        Name = name;
        _level = level;
    }

    /// <summary>The level's name, used on signage.</summary>
    public string Name { get; }

    /// <summary>Bays still free.</summary>
    public int SpacesFree => _level.SpacesFree;

    /// <summary>Admits a vehicle and, if it fits, announces the new occupancy.</summary>
    public bool TryAdmit(Vehicle vehicle)
    {
        if (!_level.TryAdmit(vehicle))
        {
            return false;
        }

        // ?.Invoke: with no subscribers the event is null, and nothing happens.
        Changed?.Invoke(this,
            new OccupancyChanged(Name, _level.SpacesUsed, _level.Capacity));

        return true;
    }
}
