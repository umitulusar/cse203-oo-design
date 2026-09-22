namespace Parking.Domain;

/// <summary>
/// Decides whether a vehicle is allowed into an area, ignoring whether it fits.
/// </summary>
/// <remarks>
/// Week 5: the rule that a Liskov-violating subclass was trying to smuggle into
/// an override. Making it a separate object means "does it fit?" and "is it
/// allowed?" stay separate questions — and it is Strategy again, one week on.
/// </remarks>
public interface IAdmissionPolicy
{
    /// <summary>A description for signage and error messages.</summary>
    string Description { get; }

    /// <summary>Whether this vehicle is permitted, ignoring available space.</summary>
    bool Allows(Vehicle vehicle);
}

/// <summary>Lets everything in. The default for an ordinary level.</summary>
public sealed class OpenToAll : IAdmissionPolicy
{
    /// <inheritdoc />
    public string Description => "Open to all vehicles";

    /// <inheritdoc />
    public bool Allows(Vehicle vehicle) => true;
}

/// <summary>Lets in only vehicles of one concrete type.</summary>
/// <typeparam name="T">The permitted vehicle type.</typeparam>
public sealed class OnlyVehiclesOfType<T> : IAdmissionPolicy
    where T : Vehicle
{
    /// <inheritdoc />
    public string Description => $"{typeof(T).Name} only";

    /// <inheritdoc />
    public bool Allows(Vehicle vehicle) => vehicle is T;
}
