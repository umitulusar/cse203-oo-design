namespace Parking.Domain;

/// <summary>A motorcycle. Occupies one bay.</summary>
public sealed class Motorcycle : Vehicle
{
    /// <summary>Creates a motorcycle with the given plate.</summary>
    public Motorcycle(LicensePlate plate) : base(plate)
    {
    }

    /// <inheritdoc />
    public override int SpacesRequired => 1;
}
