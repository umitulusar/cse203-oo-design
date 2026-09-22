namespace Parking.Antipatterns;

/// <summary>
/// COUNTEREXAMPLE — do not copy. A private field wrapped in a getter and a
/// setter, which students often believe is encapsulation.
/// </summary>
/// <remarks>
/// Compare with LicensePlate in Parking.Domain. The field here is private and
/// the accessors are public, so it looks encapsulated — but no rule is
/// protected, so a caller can still store a blank plate. Only the syntax
/// changed.
/// </remarks>
public sealed class AccessorOnlyPlate
{
    private string _plate = "";

    /// <summary>Returns the stored plate.</summary>
    public string GetPlate() => _plate;

    /// <summary>Stores any string at all, including a blank one.</summary>
    public void SetPlate(string value) => _plate = value;
}
