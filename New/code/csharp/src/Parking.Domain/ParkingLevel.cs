namespace Parking.Domain;

/// <summary>
/// One level of the car park, with a fixed number of bays.
/// </summary>
/// <remarks>
/// This is the payoff for the abstract <see cref="Vehicle"/>: nothing here asks
/// what kind of vehicle it is holding. Adding a new vehicle type does not change
/// a single line of this class - which is the Open-Closed Principle, arriving in
/// Week 4 before we have a name for it.
/// </remarks>
public sealed class ParkingLevel
{
    private readonly List<Vehicle> _parked = [];

    /// <summary>Total bays on this level.</summary>
    public int Capacity { get; }

    /// <summary>Creates a level with the given number of bays.</summary>
    /// <exception cref="ArgumentOutOfRangeException">Capacity is not positive.</exception>
    public ParkingLevel(int capacity)
    {
        ArgumentOutOfRangeException.ThrowIfNegativeOrZero(capacity);
        Capacity = capacity;
    }

    /// <summary>Bays currently occupied.</summary>
    public int SpacesUsed => _parked.Sum(vehicle => vehicle.SpacesRequired);

    /// <summary>Bays still available.</summary>
    public int SpacesFree => Capacity - SpacesUsed;

    /// <summary>The vehicles currently parked, in arrival order.</summary>
    public IReadOnlyList<Vehicle> Parked => _parked;

    /// <summary>Admits a vehicle if it fits.</summary>
    /// <returns><c>true</c> if the vehicle was admitted; otherwise <c>false</c>.</returns>
    public bool TryAdmit(Vehicle vehicle)
    {
        ArgumentNullException.ThrowIfNull(vehicle);

        if (vehicle.SpacesRequired > SpacesFree)
        {
            return false;
        }

        _parked.Add(vehicle);
        return true;
    }
}
