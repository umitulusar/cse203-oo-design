namespace Parking.Domain;

/// <summary>An ordinary car. Occupies one bay.</summary>
public sealed class Car : Vehicle
{
    /// <summary>Creates a car with the given plate.</summary>
    public Car(LicensePlate plate) : base(plate)
    {
    }

    /// <inheritdoc />
    public override int SpacesRequired => 1;
}
