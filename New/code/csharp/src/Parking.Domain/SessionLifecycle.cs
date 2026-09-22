namespace Parking.Domain;

/// <summary>
/// Holds a session's current state and forwards requests to it.
/// </summary>
/// <remarks>
/// Week 9. This is the Context in the State pattern, and notice how little it
/// does: it keeps a reference and replaces it with whatever the state returns.
/// There is not one <c>if</c> in this class.
/// <para>
/// Compare with FlagBasedSession in Parking.Antipatterns, where every method
/// begins by re-deriving the state from three booleans.
/// </para>
/// </remarks>
public sealed class SessionLifecycle
{
    /// <summary>Starts a lifecycle in the Parked state.</summary>
    public SessionLifecycle() => State = new Parked();

    /// <summary>The current state.</summary>
    public ISessionState State { get; private set; }

    /// <summary>The current state's name, for signage and logs.</summary>
    public string StateName => State.Name;

    /// <summary>Takes payment, moving to whatever state follows.</summary>
    public void Pay(Money amount) => State = State.Pay(amount);

    /// <summary>Opens the barrier, moving to whatever state follows.</summary>
    public void Exit() => State = State.Exit();
}
