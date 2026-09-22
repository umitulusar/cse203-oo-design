namespace Parking.Antipatterns;

/// <summary>
/// COUNTEREXAMPLE — do not copy. The Week 1 "what if it were not abstract"
/// picture: a base class that answers a value itself, instead of leaving the
/// decision to its subclasses.
/// </summary>
/// <remarks>
/// Compare with Vehicle in Parking.Domain, where SpacesRequired has no body at
/// all. Here it has a "sensible" default of 1 — and that default is exactly
/// what lets ForgottenMinibus below compile with a silently wrong answer.
/// </remarks>
public abstract class DefaultAnsweringVehicle
{
    /// <summary>How many bays this vehicle needs. Overridable, not required — which is the problem.</summary>
    public virtual int SpacesRequired => 1;
}
