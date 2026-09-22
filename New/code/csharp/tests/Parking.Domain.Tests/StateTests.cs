using NUnit.Framework;
using Parking.Antipatterns;
using Parking.Domain;

namespace Parking.Domain.Tests;

/// <summary>Week 9: the State pattern, and the flags it replaces.</summary>
[TestFixture]
public class StateTests
{
    [Test]
    public void The_happy_path_walks_the_three_states()
    {
        var session = new SessionLifecycle();
        Assert.That(session.StateName, Is.EqualTo("Parked"));

        session.Pay(Money.Lira(60m));
        Assert.That(session.StateName, Is.EqualTo("Paid"));

        session.Exit();
        Assert.That(session.StateName, Is.EqualTo("Exited"));
    }

    [Test]
    public void You_cannot_leave_without_paying()
    {
        var session = new SessionLifecycle();

        var error = Assert.Throws<InvalidOperationException>(() => session.Exit());

        Assert.That(error!.Message, Does.Contain("has not been paid"));
        Assert.That(session.StateName, Is.EqualTo("Parked"), "a refused transition must not change state");
    }

    [Test]
    public void You_cannot_pay_twice()
    {
        var session = new SessionLifecycle();
        session.Pay(Money.Lira(60m));

        Assert.Throws<InvalidOperationException>(() => session.Pay(Money.Lira(60m)));
    }

    [Test]
    public void Nothing_happens_after_exit()
    {
        var session = new SessionLifecycle();
        session.Pay(Money.Lira(60m));
        session.Exit();

        Assert.Multiple(() =>
        {
            Assert.Throws<InvalidOperationException>(() => session.Pay(Money.Lira(10m)));
            Assert.Throws<InvalidOperationException>(() => session.Exit());
        });
    }

    [Test]
    public void The_paid_state_carries_what_was_paid()
    {
        var session = new SessionLifecycle();
        session.Pay(Money.Lira(60m));

        // The state is not a label - it holds the data that only makes sense here.
        Assert.That(((Paid)session.State).Amount, Is.EqualTo(Money.Lira(60m)));
    }

    [Test]
    public void The_flag_version_can_represent_leaving_without_paying()
    {
        var bad = new FlagBasedSession();

        bad.CorruptViaBug();

        // Three booleans, eight combinations, four of them illegal - and the
        // type permits every one. This is what the State pattern removes.
        Assert.That(bad.HasExited, Is.True);
        Assert.That(bad.HasPaid, Is.False);
    }
}
