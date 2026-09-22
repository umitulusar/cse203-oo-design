package edu.akdeniz.cse203.parking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.akdeniz.cse203.parking.antipatterns.ResultVisitor;
import edu.akdeniz.cse203.parking.antipatterns.VisitorPaymentResult;
import java.math.BigDecimal;
import java.time.Duration;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Week 11: closed sets, exhaustive matching, and the Visitor it replaces. */
class SealedHierarchyTest {

    @Test
    @DisplayName("an approval opens the barrier")
    void approvalOpensBarrier() {
        PaymentResult result = new PaymentResult.Approved(Money.lira("60"), "AUTH-991");

        assertTrue(BarrierPolicy.decide(result).startsWith("Barrier opening"));
    }

    @Test
    @DisplayName("a refusal explains itself")
    void refusalExplainsItself() {
        PaymentResult result = new PaymentResult.Declined("insufficient funds");

        assertTrue(BarrierPolicy.decide(result).contains("insufficient funds"));
    }

    @Test
    @DisplayName("a pending result says when to retry")
    void pendingResultSaysWhenToRetry() {
        PaymentResult result = new PaymentResult.Pending(Duration.ofSeconds(30));

        assertTrue(BarrierPolicy.decide(result).contains("30 seconds"));
    }

    @Test
    @DisplayName("each case carries only the data that case needs")
    void eachCaseCarriesOnlyItsOwnData() {
        // Approved has an auth code; Declined has a reason; Pending has a delay.
        // No object has a null field standing in for "not applicable".
        var approved = new PaymentResult.Approved(Money.lira("60"), "AUTH-991");
        var declined = new PaymentResult.Declined("expired card");

        assertEquals("AUTH-991", approved.authorisationCode());
        assertEquals("expired card", declined.reason());
    }

    @Test
    @DisplayName("results are records, so they compare by value")
    void resultsCompareByValue() {
        assertEquals(new PaymentResult.Declined("expired card"), new PaymentResult.Declined("expired card"));
    }

    @Test
    @DisplayName("the visitor version reaches the same answer with far more ceremony")
    void visitorVersionReachesSameAnswer() {
        VisitorPaymentResult result = new VisitorPaymentResult.Declined("expired card");

        var message = result.accept(new MessageVisitor());

        assertTrue(message.contains("expired card"));
    }

    /** One class, three methods, to do what one switch expression does. */
    private static final class MessageVisitor implements ResultVisitor<String> {

        @Override
        public String visitApproved(BigDecimal amount, String authorisationCode) {
            return "Barrier opening. Paid " + amount + ", auth " + authorisationCode + ".";
        }

        @Override
        public String visitDeclined(String reason) {
            return "Payment refused: " + reason + ". Please try another card.";
        }

        @Override
        public String visitPending(Duration retryAfter) {
            return "Waiting for the bank. Retrying in " + retryAfter.toSeconds() + " seconds.";
        }
    }
}
