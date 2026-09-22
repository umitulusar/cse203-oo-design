namespace Parking.Domain;

/// <summary>
/// What happened when the terminal tried to take payment.
/// </summary>
/// <remarks>
/// Week 11. Exactly one of three things is true, and the type says so: an
/// abstract record with a private constructor, so no fourth case can be added
/// from outside this file.
/// <para>
/// Java expresses this directly — <c>sealed interface PaymentResult permits
/// Approved, Declined, Pending</c> — and its switch is checked for exhaustiveness
/// by the compiler. C# 14 has no closed hierarchy, so a switch expression still
/// wants a discard arm. Closed hierarchies and union types arrive in C# 15
/// with .NET 11 in November 2026; until then this is the closest C# gets, and
/// the private constructor is what keeps the set closed.
/// </para>
/// </remarks>
public abstract record PaymentResult
{
    // Private constructor: only the nested types below can derive from this.
    private PaymentResult()
    {
    }

    /// <summary>The payment succeeded.</summary>
    /// <param name="Amount">What was taken.</param>
    /// <param name="AuthorisationCode">The bank's reference.</param>
    public sealed record Approved(Money Amount, string AuthorisationCode) : PaymentResult;

    /// <summary>The payment was refused.</summary>
    /// <param name="Reason">Why the bank refused it.</param>
    public sealed record Declined(string Reason) : PaymentResult;

    /// <summary>The bank has not answered yet.</summary>
    /// <param name="RetryAfter">How long to wait before asking again.</param>
    public sealed record Pending(TimeSpan RetryAfter) : PaymentResult;
}
