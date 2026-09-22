package edu.akdeniz.cse203.parking.antipatterns;

import java.math.BigDecimal;
import java.time.Duration;

/**
 * COUNTEREXAMPLE - not wrong, but obsolete. The Week 11 "before" picture.
 *
 * <p>Visitor exists because older languages could not switch on type safely.
 * It gets you compile-time exhaustiveness: add a case to the visitor interface
 * and every implementation fails to compile until it handles the new case.
 *
 * <p>That guarantee is real, and it cost three types, an {@code accept} method
 * on every node, and a level of indirection that makes the call stack hard to
 * read. Sealed hierarchies with exhaustive pattern matching (see
 * {@link edu.akdeniz.cse203.parking.PaymentResult}) give you the same
 * guarantee for free - which is why this course teaches the switch and
 * mentions Visitor only as the workaround it was.
 */
public abstract class VisitorPaymentResult {

    private VisitorPaymentResult() {
    }

    /**
     * Dispatches to the right method on the visitor.
     *
     * @param visitor the visitor to dispatch to
     * @param <T>      what the visit produces
     * @return the result of visiting
     */
    public abstract <T> T accept(ResultVisitor<T> visitor);

    /** An approved payment. */
    public static final class Approved extends VisitorPaymentResult {

        private final BigDecimal amount;
        private final String authorisationCode;

        /**
         * Creates an approval.
         *
         * @param amount            what was taken
         * @param authorisationCode the bank's reference
         */
        public Approved(BigDecimal amount, String authorisationCode) {
            this.amount = amount;
            this.authorisationCode = authorisationCode;
        }

        @Override
        public <T> T accept(ResultVisitor<T> visitor) {
            return visitor.visitApproved(amount, authorisationCode);
        }
    }

    /** A refused payment. */
    public static final class Declined extends VisitorPaymentResult {

        private final String reason;

        /**
         * Creates a refusal.
         *
         * @param reason why the bank refused it
         */
        public Declined(String reason) {
            this.reason = reason;
        }

        @Override
        public <T> T accept(ResultVisitor<T> visitor) {
            return visitor.visitDeclined(reason);
        }
    }

    /** A result the bank has not returned yet. */
    public static final class Pending extends VisitorPaymentResult {

        private final Duration retryAfter;

        /**
         * Creates a pending result.
         *
         * @param retryAfter how long to wait
         */
        public Pending(Duration retryAfter) {
            this.retryAfter = retryAfter;
        }

        @Override
        public <T> T accept(ResultVisitor<T> visitor) {
            return visitor.visitPending(retryAfter);
        }
    }
}
