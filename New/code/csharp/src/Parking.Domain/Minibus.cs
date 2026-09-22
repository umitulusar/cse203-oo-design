namespace Parking.Domain;

/// <summary>A campus minibus. Too long for one bay, so it occupies two.</summary>
public sealed class Minibus : Vehicle
{
    /// <summary>Creates a minibus with the given plate.</summary>
    public Minibus(LicensePlate plate) : base(plate)
    {
    }

    /// <inheritdoc />
    public override int SpacesRequired => 2;
}
