using NUnit.Framework;
using Parking.Antipatterns;
using Parking.Domain;

namespace Parking.Domain.Tests;

/// <summary>Week 8: Observer, and the tight coupling it replaces.</summary>
[TestFixture]
public class ObserverTests
{
    private static Car CarWith(string plate) => new(new LicensePlate(plate));

    [Test]
    public void A_level_with_no_subscribers_still_works()
    {
        var level = new MonitoredLevel("L1", new ParkingLevel(10));

        // No subscribers: the event is null and nothing is invoked.
        Assert.That(level.TryAdmit(CarWith("07ABC123")), Is.True);
        Assert.That(level.SpacesFree, Is.EqualTo(9));
    }

    [Test]
    public void Every_subscriber_is_told_and_the_level_knows_none_of_them()
    {
        var level = new MonitoredLevel("L1", new ParkingLevel(3));
        var shown = new List<string>();
        var alerts = new List<string>();

        level.Changed += (_, e) => shown.Add($"Free: {e.SpacesFree}");
        level.Changed += (_, e) => { if (e.IsFull) alerts.Add($"{e.LevelName} full"); };

        level.TryAdmit(CarWith("07AAA111"));
        level.TryAdmit(CarWith("07BBB222"));
        level.TryAdmit(CarWith("07CCC333"));

        Assert.That(shown, Is.EqualTo(new[] { "Free: 2", "Free: 1", "Free: 0" }));
        Assert.That(alerts, Is.EqualTo(new[] { "L1 full" }));
    }

    [Test]
    public void A_subscriber_can_leave()
    {
        var level = new MonitoredLevel("L1", new ParkingLevel(10));
        var seen = 0;
        void Handler(object? sender, OccupancyChanged e) => seen++;

        level.Changed += Handler;
        level.TryAdmit(CarWith("07AAA111"));
        level.Changed -= Handler;
        level.TryAdmit(CarWith("07BBB222"));

        Assert.That(seen, Is.EqualTo(1), "unsubscribing must actually stop delivery");
    }

    [Test]
    public void Nothing_is_announced_when_the_vehicle_does_not_fit()
    {
        var level = new MonitoredLevel("L1", new ParkingLevel(1));
        var seen = 0;
        level.Changed += (_, _) => seen++;

        level.TryAdmit(new Minibus(new LicensePlate("07BUS42")));

        Assert.That(seen, Is.Zero, "a refused vehicle changed nothing, so there is nothing to announce");
    }

    [Test]
    public void The_counterexample_forces_every_caller_to_supply_both_collaborators()
    {
        // A test about parking arithmetic has to build a display and a logger
        // it does not care about, because ChattyLevel demands them.
        var display = new ConcreteDisplay();
        var logger = new ConcreteLogger();
        var chatty = new ChattyLevel(2, display, logger);

        chatty.TryAdmit(1);

        Assert.That(display.LastShown, Is.EqualTo("Spaces free: 1"));
        Assert.That(logger.Lines, Has.Count.EqualTo(1));
    }
}
