package edu.akdeniz.cse203.parking;

/**
 * Decides what the barrier does about a payment result.
 *
 * <p>Week 11. This is the switch that Week 4 told you to avoid - and it is fine
 * here, for a reason worth being precise about.
 *
 * <p>Week 4's switch was over a set that KEEPS GROWING: marketing invents
 * tariffs. This one is over a set that is CLOSED: a bank either approves,
 * declines, or has not answered. Nobody is going to invent a fourth answer, and
 * the sealed interface means nobody can.
 *
 * <p>Look at what is NOT here: there is no {@code default} branch. Because
 * {@link PaymentResult} is sealed, the compiler knows these three cases are all
 * of them. Add a fourth to the interface and this method stops compiling - which
 * is exactly the guarantee the Visitor pattern used to buy with three extra
 * types.
 */
public final class BarrierPolicy {

    private BarrierPolicy() {
    }

    /**
     * Returns what the terminal should display and do.
     *
     * @param result the bank's answer
     * @return the message for the driver
     */
    public static String decide(PaymentResult result) {
        return switch (result) {
            case PaymentResult.Approved(Money amount, String code) ->
                    "Barrier opening. Paid " + amount + ", auth " + code + ".";
            case PaymentResult.Declined(String reason) ->
                    "Payment refused: " + reason + ". Please try another card.";
            case PaymentResult.Pending(var retryAfter) ->
                    "Waiting for the bank. Retrying in " + retryAfter.toSeconds() + " seconds.";
        };
    }
}
