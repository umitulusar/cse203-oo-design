namespace Parking.Domain;

/// <summary>
/// An area of the car park with an admission rule, built by composition.
/// </summary>
/// <remarks>
/// Week 5: the replacement for a Liskov-violating subclass. This class HAS a
/// level and HAS a policy; it is not a special kind of level. Nothing that holds
/// a ParkingLevel can be handed one of these by mistake, so nothing can be
/// surprised by it.
/// <para>
/// Note also that a restricted area can be reconfigured at run time by
/// constructing it with a different policy. A subclass hierarchy is fixed when
/// you compile it.
/// </para>
/// </remarks>
public sealed class RestrictedArea
{
    private readonly ParkingLevel _level;
    private readonly IAdmissionPolicy _policy;

    /// <summary>Wraps a level with an admission rule.</summary>
    public RestrictedArea(ParkingLevel level, IAdmissionPolicy policy)
    {
        ArgumentNullException.ThrowIfNull(level);
        ArgumentNullException.ThrowIfNull(policy);
        _level = level;
        _policy = policy;
    }

    /// <summary>What the signage says.</summary>
    public string Description => _policy.Description;

    /// <summary>Bays still available, regardless of who may use them.</summary>
    public int SpacesFree => _level.SpacesFree;

    /// <summary>Why a vehicle was turned away, or <c>null</c> if it was admitted.</summary>
    public string? Refuse(Vehicle vehicle)
    {
        ArgumentNullException.ThrowIfNull(vehicle);

        if (!_policy.Allows(vehicle))
            return $"{Description}: {vehicle.Plate} is not permitted here.";

        if (vehicle.SpacesRequired > _level.SpacesFree)
            return $"No room: {vehicle.Plate} needs {vehicle.SpacesRequired} bays.";

        return null;
    }

    /// <summary>Admits a vehicle if the policy allows it and it fits.</summary>
    public bool TryAdmit(Vehicle vehicle) =>
        Refuse(vehicle) is null && _level.TryAdmit(vehicle);
}
