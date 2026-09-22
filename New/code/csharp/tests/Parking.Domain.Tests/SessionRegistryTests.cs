using NUnit.Framework;
using Parking.Domain;

namespace Parking.Domain.Tests;

[TestFixture]
public class SessionRegistryTests
{
    private static readonly DateTimeOffset Nine =
        new(2026, 3, 2, 9, 0, 0, TimeSpan.FromHours(3));

    [Test]
    public void Admitting_issues_a_ticket_timed_by_the_clock()
    {
        var clock = new FixedClock(Nine);
        var registry = new SessionRegistry(clock);

        var session = registry.Admit(new Car(new LicensePlate("07ABC123")));

        Assert.That(session.EntryTime, Is.EqualTo(Nine));
        Assert.That(session.IsOpen, Is.True);
        Assert.That(registry.OpenCount, Is.EqualTo(1));
    }

    [Test]
    public void Releasing_closes_the_session_and_measures_the_stay()
    {
        var clock = new FixedClock(Nine);
        var registry = new SessionRegistry(clock);
        var session = registry.Admit(new Car(new LicensePlate("07ABC123")));

        clock.Advance(TimeSpan.FromHours(2.5));
        var closed = registry.Release(session.Ticket.Number);

        Assert.That(closed.IsOpen, Is.False);
        Assert.That(closed.Stay, Is.EqualTo(TimeSpan.FromHours(2.5)));
        Assert.That(registry.OpenCount, Is.Zero);
    }

    [Test]
    public void An_unknown_ticket_cannot_be_released()
    {
        var registry = new SessionRegistry(new FixedClock(Nine));

        Assert.Throws<KeyNotFoundException>(() => registry.Release("T9999"));
    }

    [Test]
    public void A_session_cannot_be_closed_twice()
    {
        var clock = new FixedClock(Nine);
        var registry = new SessionRegistry(clock);
        var session = registry.Admit(new Car(new LicensePlate("07ABC123")));
        registry.Release(session.Ticket.Number);

        Assert.Throws<InvalidOperationException>(() => session.Close(clock.Now));
    }

    [Test]
    public void A_ticket_cannot_be_paired_with_a_different_vehicle()
    {
        var ticket = new Ticket("T0001", new LicensePlate("07ABC123"), Nine);
        var otherCar = new Car(new LicensePlate("07ZZZ999"));

        Assert.Throws<ArgumentException>(() => new ParkingSession(ticket, otherCar));
    }
}
