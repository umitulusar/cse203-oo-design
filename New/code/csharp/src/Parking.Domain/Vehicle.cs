namespace Parking.Domain;

/// <summary>
/// Something that can occupy space in the car park.
/// </summary>
/// <remarks>
/// Abstract because "a vehicle" is never parked - a car or a minibus is. The base
/// class holds what every vehicle has (a plate) and declares what every vehicle
/// must answer (how much space it needs) without deciding the answer.
/// </remarks>
public abstract class Vehicle
{
    /// <summary>The vehicle's licence plate.</summary>
    public LicensePlate Plate { get; }

    /// <summary>Initialises the shared state every vehicle has.</summary>
    protected Vehicle(LicensePlate plate) => Plate = plate;

    /// <summary>How many standard bays this vehicle occupies.</summary>
    public abstract int SpacesRequired { get; }

    /// <inheritdoc />
    public override string ToString() => $"{GetType().Name} {Plate}";
}
