namespace Parking.Antipatterns;

/// <summary>Visits each kind of result. One method per case, forever.</summary>
/// <typeparam name="T">What the visit produces.</typeparam>
public interface IResultVisitor<out T>
{
    /// <summary>Handles an approval.</summary>
    T VisitApproved(decimal amount, string authorisationCode);

    /// <summary>Handles a refusal.</summary>
    T VisitDeclined(string reason);

    /// <summary>Handles a pending result.</summary>
    T VisitPending(TimeSpan retryAfter);
}

/// <summary>
/// COUNTEREXAMPLE — not wrong, but obsolete. The Week 11 "before" picture.
/// </summary>
/// <remarks>
/// Visitor exists because older languages could not switch on type safely. It
/// gets you compile-time exhaustiveness: add a case to the visitor interface and
/// every implementation fails to compile until it handles the new case.
/// <para>
/// That guarantee is real, and it cost three types, an Accept method on every
/// node, and a level of indirection that makes the call stack hard to read.
/// Sealed hierarchies with exhaustive pattern matching give you the same
/// guarantee for free — which is why this course teaches the switch and mentions
/// Visitor only as the workaround it was.
/// </para>
/// </remarks>
public abstract class VisitorPaymentResult
{
    private VisitorPaymentResult()
    {
    }

    /// <summary>Dispatches to the right method on the visitor.</summary>
    public abstract T Accept<T>(IResultVisitor<T> visitor);

    /// <summary>An approved payment.</summary>
    public sealed class Approved : VisitorPaymentResult
    {
        /// <summary>Creates an approval.</summary>
        public Approved(decimal amount, string authorisationCode)
        {
            Amount = amount;
            AuthorisationCode = authorisationCode;
        }

        /// <summary>What was taken.</summary>
        public decimal Amount { get; }

        /// <summary>The bank's reference.</summary>
        public string AuthorisationCode { get; }

        /// <inheritdoc />
        public override T Accept<T>(IResultVisitor<T> visitor) =>
            visitor.VisitApproved(Amount, AuthorisationCode);
    }

    /// <summary>A refused payment.</summary>
    public sealed class Declined : VisitorPaymentResult
    {
        /// <summary>Creates a refusal.</summary>
        public Declined(string reason) => Reason = reason;

        /// <summary>Why the bank refused it.</summary>
        public string Reason { get; }

        /// <inheritdoc />
        public override T Accept<T>(IResultVisitor<T> visitor) => visitor.VisitDeclined(Reason);
    }

    /// <summary>A result the bank has not returned yet.</summary>
    public sealed class Pending : VisitorPaymentResult
    {
        /// <summary>Creates a pending result.</summary>
        public Pending(TimeSpan retryAfter) => RetryAfter = retryAfter;

        /// <summary>How long to wait.</summary>
        public TimeSpan RetryAfter { get; }

        /// <inheritdoc />
        public override T Accept<T>(IResultVisitor<T> visitor) => visitor.VisitPending(RetryAfter);
    }
}
