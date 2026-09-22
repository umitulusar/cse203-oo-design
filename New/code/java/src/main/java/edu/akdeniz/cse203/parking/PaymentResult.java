package edu.akdeniz.cse203.parking;

import java.time.Duration;

/**
 * What happened when the terminal tried to take payment.
 *
 * <p>Week 11. Exactly one of three things is true, and the type says so.
 *
 * <p>The {@code permits} clause is omitted deliberately: when every
 * implementation is declared in the same file, Java infers the permitted set.
 * The hierarchy is still closed - nothing outside this file can implement it.
 *
 * <p>This is the case where Java is ahead of C#. A sealed interface lets the
 * compiler prove a switch is exhaustive, so {@link BarrierPolicy} needs no
 * default branch. C# 14 has no closed hierarchy and still wants a discard arm;
 * closed hierarchies and union types arrive in C# 15 with .NET 11 in November
 * 2026.
 */
public sealed interface PaymentResult {

    /**
     * The payment succeeded.
     *
     * @param amount            what was taken
     * @param authorisationCode the bank's reference
     */
    record Approved(Money amount, String authorisationCode) implements PaymentResult {
    }

    /**
     * The payment was refused.
     *
     * @param reason why the bank refused it
     */
    record Declined(String reason) implements PaymentResult {
    }

    /**
     * The bank has not answered yet.
     *
     * @param retryAfter how long to wait before asking again
     */
    record Pending(Duration retryAfter) implements PaymentResult {
    }
}
