package edu.akdeniz.cse203.parking.antipatterns;

import java.math.BigDecimal;
import java.time.Duration;

/**
 * Visits each kind of result. One method per case, forever.
 *
 * @param <T> what the visit produces
 */
public interface ResultVisitor<T> {

    /**
     * Handles an approval.
     *
     * @param amount            what was taken
     * @param authorisationCode the bank's reference
     * @return the result of visiting
     */
    T visitApproved(BigDecimal amount, String authorisationCode);

    /**
     * Handles a refusal.
     *
     * @param reason why the bank refused it
     * @return the result of visiting
     */
    T visitDeclined(String reason);

    /**
     * Handles a pending result.
     *
     * @param retryAfter how long to wait
     * @return the result of visiting
     */
    T visitPending(Duration retryAfter);
}
