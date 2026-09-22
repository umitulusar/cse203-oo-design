namespace Parking.Antipatterns;

/// <summary>
/// COUNTEREXAMPLE — do not copy. The Week 9 "before" picture: a lifecycle
/// tracked with boolean flags.
/// </summary>
/// <remarks>
/// Three booleans give eight combinations. Only four of them are legal, and
/// nothing in the type stops the other four from existing. Every method has to
/// re-derive "what state am I in?" from the flags, and every new rule adds
/// another condition to every method.
/// <para>
/// The tell: <c>_hasExited &amp;&amp; !_hasPaid</c> is representable, and it means
/// a car left without paying.
/// </para>
/// </remarks>
public sealed class FlagBasedSession
{
    private bool _isParked = true;
    private bool _hasPaid;
    private bool _hasExited;

    /// <summary>Whether the driver has paid.</summary>
    public bool HasPaid => _hasPaid;

    /// <summary>Whether the vehicle has left.</summary>
    public bool HasExited => _hasExited;

    /// <summary>Takes payment, if the tangle of conditions allows it.</summary>
    public void Pay()
    {
        if (!_isParked || _hasExited)
        {
            throw new InvalidOperationException("Cannot pay now.");
        }

        _hasPaid = true;
    }

    /// <summary>Opens the barrier, if the tangle of conditions allows it.</summary>
    public void Exit()
    {
        if (!_hasPaid || _hasExited)
        {
            throw new InvalidOperationException("Cannot exit now.");
        }

        _hasExited = true;
        _isParked = false;
    }

    /// <summary>
    /// Forces the illegal combination, to prove the type permits it.
    /// </summary>
    /// <remarks>
    /// A real system would reach this state through a bug, not a method. It is a
    /// method here only so a test can demonstrate that the state is reachable.
    /// </remarks>
    public void CorruptViaBug()
    {
        _hasExited = true;
        _hasPaid = false;
    }
}
