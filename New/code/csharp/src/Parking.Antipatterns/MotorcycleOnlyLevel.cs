namespace Parking.Antipatterns;

/// <summary>
/// COUNTEREXAMPLE — do not copy. The Week 5 Liskov violation.
/// </summary>
/// <remarks>
/// It looks harmless: a level that only takes motorcycles. But the base class
/// promised "admits a vehicle if there is room", and this subclass refuses even
/// when there is room. Any code holding an OpenParkingLevel now has to know
/// which kind it really has — which is exactly what polymorphism was supposed to
/// remove.
/// <para>
/// The formal statement: a subclass may WEAKEN a precondition but never
/// STRENGTHEN it. "there is room" became "there is room AND it is a motorcycle".
/// </para>
/// </remarks>
public sealed class MotorcycleOnlyLevel : OpenParkingLevel
{
    /// <summary>Creates a motorcycle-only level.</summary>
    public MotorcycleOnlyLevel(int capacity) : base(capacity)
    {
    }

    /// <inheritdoc />
    public override bool TryAdmit(string vehicleKind)
    {
        // The extra condition the base class never mentioned.
        if (!string.Equals(vehicleKind, "Motorcycle", StringComparison.OrdinalIgnoreCase))
        {
            return false;
        }

        return base.TryAdmit(vehicleKind);
    }
}
