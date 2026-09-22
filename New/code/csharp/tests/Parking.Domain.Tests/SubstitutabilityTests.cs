using NUnit.Framework;
using Parking.Antipatterns;
using Parking.Domain;

namespace Parking.Domain.Tests;

/// <summary>Week 5: Liskov, and the composition that replaces the bad subclass.</summary>
[TestFixture]
public class SubstitutabilityTests
{
    /// <summary>
    /// The contract every OpenParkingLevel is supposed to honour: if there is
    /// room, the vehicle gets in. Run it against a base instance and it passes.
    /// </summary>
    private static bool AdmitsWhenThereIsRoom(OpenParkingLevel level)
    {
        return level.TryAdmit("Car");
    }

    [Test]
    public void The_base_class_honours_its_own_contract()
    {
        Assert.That(AdmitsWhenThereIsRoom(new OpenParkingLevel(10)), Is.True);
    }

    [Test]
    public void The_subclass_breaks_it_while_still_compiling()
    {
        // Same method, same declared type, empty level - and a different answer.
        // That is a Liskov violation: the caller cannot substitute one for the other.
        Assert.That(AdmitsWhenThereIsRoom(new MotorcycleOnlyLevel(10)), Is.False);
    }

    [Test]
    public void Composition_keeps_fits_and_permitted_as_separate_questions()
    {
        var area = new RestrictedArea(new ParkingLevel(10), new OnlyVehiclesOfType<Motorcycle>());

        var car = new Car(new LicensePlate("07ABC123"));

        Assert.That(area.TryAdmit(car), Is.False);
        Assert.That(area.Refuse(car), Does.Contain("not permitted"));
        Assert.That(area.SpacesFree, Is.EqualTo(10), "refusing must not consume a bay");
    }

    [Test]
    public void A_restricted_area_still_admits_what_it_permits()
    {
        var area = new RestrictedArea(new ParkingLevel(10), new OnlyVehiclesOfType<Motorcycle>());

        Assert.That(area.TryAdmit(new Motorcycle(new LicensePlate("07MOT01"))), Is.True);
        Assert.That(area.SpacesFree, Is.EqualTo(9));
    }

    [Test]
    public void The_two_refusal_reasons_are_told_apart()
    {
        var full = new RestrictedArea(new ParkingLevel(1), new OpenToAll());
        full.TryAdmit(new Car(new LicensePlate("07AAA111")));

        Assert.That(full.Refuse(new Car(new LicensePlate("07BBB222"))), Does.Contain("No room"));
    }
}
