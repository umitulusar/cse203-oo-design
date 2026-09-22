namespace Parking.Antipatterns;

/// <summary>
/// COUNTEREXAMPLE — do not copy. A subclass that forgets to override
/// SpacesRequired — and compiles anyway, silently claiming one bay instead of
/// two.
/// </summary>
/// <remarks>
/// This is the exact mistake `abstract` makes impossible in Minibus: there,
/// forgetting to override SpacesRequired is a compile error, not a wrong
/// answer nobody notices.
/// </remarks>
public sealed class ForgottenMinibus : DefaultAnsweringVehicle
{
    // No override here. That is the point.
}
