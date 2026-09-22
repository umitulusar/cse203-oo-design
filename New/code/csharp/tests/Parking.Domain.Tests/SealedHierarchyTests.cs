using NUnit.Framework;
using Parking.Antipatterns;
using Parking.Domain;

namespace Parking.Domain.Tests;

/// <summary>Week 11: closed sets, exhaustive matching, and the Visitor it replaces.</summary>
[TestFixture]
public class SealedHierarchyTests
{
    [Test]
    public void An_approval_opens_the_barrier()
    {
        PaymentResult result = new PaymentResult.Approved(Money.Lira(60m), "AUTH-991");

        Assert.That(BarrierPolicy.Decide(result), Does.StartWith("Barrier opening"));
    }

    [Test]
    public void A_refusal_explains_itself()
    {
        PaymentResult result = new PaymentResult.Declined("insufficient funds");

        Assert.That(BarrierPolicy.Decide(result), Does.Contain("insufficient funds"));
    }

    [Test]
    public void A_pending_result_says_when_to_retry()
    {
        PaymentResult result = new PaymentResult.Pending(TimeSpan.FromSeconds(30));

        Assert.That(BarrierPolicy.Decide(result), Does.Contain("30 seconds"));
    }

    [Test]
    public void Each_case_carries_only_the_data_that_case_needs()
    {
        // Approved has an auth code; Declined has a reason; Pending has a delay.
        // No object has a null field standing in for "not applicable".
        var approved = new PaymentResult.Approved(Money.Lira(60m), "AUTH-991");
        var declined = new PaymentResult.Declined("expired card");

        Assert.That(approved.AuthorisationCode, Is.EqualTo("AUTH-991"));
        Assert.That(declined.Reason, Is.EqualTo("expired card"));
    }

    [Test]
    public void Results_are_records_so_they_compare_by_value()
    {
        Assert.That(new PaymentResult.Declined("expired card"),
            Is.EqualTo(new PaymentResult.Declined("expired card")));
    }

    [Test]
    public void The_visitor_version_reaches_the_same_answer_with_far_more_ceremony()
    {
        VisitorPaymentResult result = new VisitorPaymentResult.Declined("expired card");

        var message = result.Accept(new MessageVisitor());

        Assert.That(message, Does.Contain("expired card"));
    }

    /// <summary>One class, three methods, to do what one switch expression does.</summary>
    private sealed class MessageVisitor : IResultVisitor<string>
    {
        public string VisitApproved(decimal amount, string authorisationCode) =>
            $"Barrier opening. Paid {amount}, auth {authorisationCode}.";

        public string VisitDeclined(string reason) =>
            $"Payment refused: {reason}. Please try another card.";

        public string VisitPending(TimeSpan retryAfter) =>
            $"Waiting for the bank. Retrying in {retryAfter.TotalSeconds:0} seconds.";
    }
}
