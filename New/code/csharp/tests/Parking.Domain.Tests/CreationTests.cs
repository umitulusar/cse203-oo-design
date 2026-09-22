using NUnit.Framework;
using Parking.Antipatterns;
using Parking.Domain;

namespace Parking.Domain.Tests;

/// <summary>Week 7: factory methods, records instead of builders, and the Singleton problem.</summary>
[TestFixture]
public class CreationTests
{
    [TestCase("CAR", 1)]
    [TestCase("mc", 1)]
    [TestCase("Minibus", 2)]
    public void The_factory_turns_barrier_data_into_a_typed_vehicle(string kind, int bays)
    {
        var vehicle = Vehicles.FromBarrier("07abc123", kind);

        Assert.That(vehicle.SpacesRequired, Is.EqualTo(bays));
        Assert.That(vehicle.Plate.Value, Is.EqualTo("07ABC123"));
    }

    [Test]
    public void The_factory_rejects_a_classification_it_does_not_know()
    {
        Assert.Throws<ArgumentException>(() => Vehicles.FromBarrier("07ABC123", "HOVERCRAFT"));
    }

    [Test]
    public void With_replaces_a_builder_for_a_record_of_optional_settings()
    {
        var quiet = CarParkConfig.Standard with { DailyCap = 90m, Levels = 2 };

        Assert.That(quiet.DailyCap, Is.EqualTo(90m));
        Assert.That(quiet.Levels, Is.EqualTo(2));
        Assert.That(quiet.HourlyRate, Is.EqualTo(20m), "untouched settings keep their value");
        Assert.That(quiet.TotalBays, Is.EqualTo(200));
    }

    [Test]
    public void The_original_config_is_unchanged_by_with()
    {
        var _ = CarParkConfig.Standard with { Levels = 9 };

        Assert.That(CarParkConfig.Standard.Levels, Is.EqualTo(3));
    }

    [Test]
    public void The_singleton_leaks_state_between_callers()
    {
        GlobalClock.ResetForTests();

        // One unrelated piece of code adjusts the global clock...
        GlobalClock.Instance.Offset = TimeSpan.FromDays(365);

        // ...and every other caller silently sees it. Nothing declared this dependency.
        Assert.That(GlobalClock.Instance.Now.Year, Is.EqualTo(1971));

        GlobalClock.ResetForTests();
    }

    [Test]
    public void The_injected_clock_has_no_such_problem()
    {
        var mine = new FixedClock(new DateTimeOffset(2026, 3, 2, 9, 0, 0, TimeSpan.Zero));
        var yours = new FixedClock(new DateTimeOffset(1999, 1, 1, 0, 0, 0, TimeSpan.Zero));

        mine.Advance(TimeSpan.FromDays(365));

        Assert.That(yours.Now.Year, Is.EqualTo(1999), "two clocks, no shared state");
    }
}
