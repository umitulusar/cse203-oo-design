namespace Parking.Antipatterns;

/// <summary>What kind of vehicle this is. The tag that makes the switch possible.</summary>
public enum VehicleKind
{
    /// <summary>A motorcycle.</summary>
    Motorcycle,

    /// <summary>An ordinary car.</summary>
    Car,

    /// <summary>A campus minibus.</summary>
    Minibus,
}

/// <summary>
/// COUNTEREXAMPLE — do not copy. The Week 1 "before" picture.
/// </summary>
/// <remarks>
/// Two things are wrong here, and both are invisible until something breaks:
/// the plate is a public field with no rule attached, so any caller may set it to
/// anything; and the type is carried as data (<see cref="Kind"/>) rather than as
/// behaviour, which forces every caller to switch on it.
/// </remarks>
public sealed class NaiveVehicle
{
    /// <summary>The plate. Public, mutable, unvalidated — anyone may write nonsense here.</summary>
    public string Plate = "";

    /// <summary>The kind tag that callers are forced to interrogate.</summary>
    public VehicleKind Kind;
}
