namespace Parking.Antipatterns;

/// <summary>
/// COUNTEREXAMPLE SUPPORT — an unsealed copy of ParkingLevel, so that Week 5 can
/// show what goes wrong when someone subclasses it.
/// </summary>
/// <remarks>
/// The real Parking.Domain.ParkingLevel is sealed precisely to prevent this.
/// Leaving a class open is a promise that every subclass will behave like the
/// base, and that is a promise you then have to keep.
/// </remarks>
public class OpenParkingLevel
{
    private readonly List<string> _parked = [];

    /// <summary>Total bays on this level.</summary>
    public int Capacity { get; }

    /// <summary>Creates a level with the given number of bays.</summary>
    public OpenParkingLevel(int capacity) => Capacity = capacity;

    /// <summary>Bays currently occupied.</summary>
    public int SpacesUsed => _parked.Count;

    /// <summary>Admits a vehicle if there is room.</summary>
    /// <returns><c>true</c> if admitted; otherwise <c>false</c>.</returns>
    public virtual bool TryAdmit(string vehicleKind)
    {
        if (SpacesUsed >= Capacity)
        {
            return false;
        }

        _parked.Add(vehicleKind);
        return true;
    }
}
