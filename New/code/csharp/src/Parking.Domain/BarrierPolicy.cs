namespace Parking.Domain;

/// <summary>
/// Decides what the barrier does about a payment result.
/// </summary>
/// <remarks>
/// Week 11. This is the switch that Week 4 told you to avoid — and it is fine
/// here, for a reason worth being precise about.
/// <para>
/// Week 4's switch was over a set that KEEPS GROWING: marketing invents tariffs.
/// This one is over a set that is CLOSED: a bank either approves, declines, or
/// has not answered. Nobody is going to invent a fourth answer, and the private
/// constructor on PaymentResult means nobody can.
/// </para>
/// <para>
/// The rule: switch on type when the set is closed and the compiler helps you.
/// Reach for Strategy when the set is open.
/// </para>
/// </remarks>
public static class BarrierPolicy
{
    /// <summary>What the terminal should display and do.</summary>
    public static string Decide(PaymentResult result) => result switch
    {
        PaymentResult.Approved approved =>
            $"Barrier opening. Paid {approved.Amount}, auth {approved.AuthorisationCode}.",

        PaymentResult.Declined declined =>
            $"Payment refused: {declined.Reason}. Please try another card.",

        PaymentResult.Pending pending =>
            $"Waiting for the bank. Retrying in {pending.RetryAfter.TotalSeconds:0} seconds.",

        // C# 14 cannot prove the list above is complete, so it wants this arm.
        // In Java 25 a sealed interface makes the equivalent switch exhaustive
        // and this line would be unnecessary - and rejected as unreachable.
        _ => throw new NotSupportedException($"Unknown payment result: {result}"),
    };
}
