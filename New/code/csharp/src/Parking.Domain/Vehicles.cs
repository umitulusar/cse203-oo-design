namespace Parking.Domain;

/// <summary>
/// Creates vehicles from the data a barrier actually has.
/// </summary>
/// <remarks>
/// Week 7: a static factory method, which is the form of "factory" you will
/// reach for nine times out of ten. Note what it buys over a constructor:
/// a name that says what it does, validation of the caller's string, and the
/// freedom to return a cached or different type later without changing callers.
/// </remarks>
public static class Vehicles
{
    /// <summary>Creates a vehicle from a plate and the barrier's classification.</summary>
    /// <exception cref="ArgumentException">The classification is not recognised.</exception>
    public static Vehicle FromBarrier(string plate, string classification)
    {
        var licensePlate = new LicensePlate(plate);

        return classification?.Trim().ToUpperInvariant() switch
        {
            "CAR" => new Car(licensePlate),
            "MOTORCYCLE" or "MC" => new Motorcycle(licensePlate),
            "MINIBUS" or "BUS" => new Minibus(licensePlate),
            _ => throw new ArgumentException(
                $"Barrier sent an unknown classification: {classification}", nameof(classification)),
        };
    }
}
