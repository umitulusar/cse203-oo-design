using NUnit.Framework;
using Parking.Antipatterns;

namespace Parking.Domain.Tests;

/// <summary>
/// These tests assert that the counterexamples really do have the weaknesses the
/// Week 1 lecture claims they have. If someone "fixes" Parking.Antipatterns, these
/// fail and the slides stop being true.
/// </summary>
[TestFixture]
public class CounterexampleTests
{
    [Test]
    public void Naive_vehicle_accepts_a_blank_plate_because_nothing_checks_it()
    {
        var vehicle = new NaiveVehicle { Plate = "   ", Kind = VehicleKind.Car };

        // No exception: the rule does not live with the data.
        Assert.That(vehicle.Plate, Is.EqualTo("   "));
    }

    [Test]
    public void Naive_vehicle_plate_can_be_overwritten_by_any_caller_at_any_time()
    {
        var vehicle = new NaiveVehicle { Plate = "07ABC123", Kind = VehicleKind.Car };

        vehicle.Plate = "";

        Assert.That(vehicle.Plate, Is.Empty);
    }

    [Test]
    public void Naive_level_throws_when_it_meets_a_kind_its_switch_does_not_know()
    {
        var level = new NaiveParkingLevel(10);
        level.Admit(new NaiveVehicle { Plate = "07XYZ99", Kind = (VehicleKind)99 });

        // The switch is exhaustive only over the kinds someone remembered to add.
        Assert.Throws<NotSupportedException>(() => _ = level.SpacesUsed);
    }

    [Test]
    public void The_designed_version_needs_no_switch_at_all()
    {
        var level = new ParkingLevel(capacity: 10);
        level.TryAdmit(new Car(new LicensePlate("07ABC123")));
        level.TryAdmit(new Minibus(new LicensePlate("07BUS42")));

        Assert.That(level.SpacesUsed, Is.EqualTo(3));
    }

    [Test]
    public void A_getter_and_setter_pair_protects_nothing()
    {
        var holder = new AccessorOnlyPlate();

        holder.SetPlate("   ");

        // Private field, public accessors, and still no rule about a plate.
        Assert.That(holder.GetPlate(), Is.EqualTo("   "));
    }

    [Test]
    public void Property_bag_accepts_a_mistyped_key_without_complaint()
    {
        var bag = new PropertyBagTariff();

        bag.Set("perHuor", 20m);   // typo: nothing checks the name

        Assert.Throws<KeyNotFoundException>(() => bag.Price(TimeSpan.FromHours(2)));
    }

    [Test]
    public void Property_bag_accepts_the_wrong_type_without_complaint()
    {
        var bag = new PropertyBagTariff();

        bag.Set("perHour", "20");  // a string where a decimal was meant

        Assert.Throws<InvalidCastException>(() => bag.Price(TimeSpan.FromHours(2)));
    }

    [Test]
    public void The_typed_design_makes_both_mistakes_impossible_to_write()
    {
        // There is no key to mistype and no cast to get wrong: the rate is a
        // constructor argument of a known type.
        var tariff = new HourlyTariff(Money.Lira(20m));

        Assert.That(tariff.PriceFor(TimeSpan.FromHours(2)), Is.EqualTo(Money.Lira(40m)));
    }
}
