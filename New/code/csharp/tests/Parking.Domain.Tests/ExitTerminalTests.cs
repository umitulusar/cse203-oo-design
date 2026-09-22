using NUnit.Framework;
using Parking.Domain;

namespace Parking.Domain.Tests;

/// <summary>Week 6: dependency inversion, and what it makes possible in a test.</summary>
[TestFixture]
public class ExitTerminalTests
{
    private static readonly DateTimeOffset Nine =
        new(2026, 3, 2, 9, 0, 0, TimeSpan.FromHours(3));

    [Test]
    public void Settling_prices_the_stay_and_sends_one_receipt()
    {
        var clock = new FixedClock(Nine);
        var receipts = new RecordingReceiptSender();
        var park = CarPark.Build(clock, receipts);

        var session = park.Sessions.Admit(new Car(new LicensePlate("07ABC123")));
        clock.Advance(TimeSpan.FromHours(3));

        var charged = park.Terminal.Settle(session.Ticket.Number, "Hourly");

        Assert.That(charged, Is.EqualTo(Money.Lira(60m)));
        Assert.That(receipts.Sent, Has.Count.EqualTo(1));
        Assert.That(receipts.Sent[0].Amount, Is.EqualTo(Money.Lira(60m)));
    }

    [Test]
    public void Staff_are_charged_nothing_and_still_get_a_receipt()
    {
        var clock = new FixedClock(Nine);
        var receipts = new RecordingReceiptSender();
        var park = CarPark.Build(clock, receipts);

        var session = park.Sessions.Admit(new Car(new LicensePlate("07STF01")));
        clock.Advance(TimeSpan.FromHours(9));

        Assert.That(park.Terminal.Settle(session.Ticket.Number, "Staff"), Is.EqualTo(Money.Zero));
        Assert.That(receipts.Sent, Has.Count.EqualTo(1));
    }

    [Test]
    public void The_daily_cap_applies_to_a_long_stay()
    {
        var clock = new FixedClock(Nine);
        var receipts = new RecordingReceiptSender();
        var park = CarPark.Build(clock, receipts);

        var session = park.Sessions.Admit(new Car(new LicensePlate("07LNG99")));
        clock.Advance(TimeSpan.FromHours(10));

        // Ten started hours would be 200 TL uncapped.
        Assert.That(park.Terminal.Settle(session.Ticket.Number, "DailyCap"),
            Is.EqualTo(Money.Lira(120m)));
    }

    [Test]
    public void The_terminal_never_mentions_a_concrete_clock_or_sender()
    {
        // Both collaborators here are test doubles. ExitTerminal cannot tell,
        // because it only ever sees the interfaces.
        var park = CarPark.Build(new FixedClock(Nine), new RecordingReceiptSender());

        Assert.That(park.Terminal, Is.Not.Null);
    }
}
