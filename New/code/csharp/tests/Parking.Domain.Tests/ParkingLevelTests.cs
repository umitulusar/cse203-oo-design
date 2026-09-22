using NUnit.Framework;
using Parking.Domain;

namespace Parking.Domain.Tests;

[TestFixture]
public class ParkingLevelTests
{
    private static LicensePlate Plate(string text) => new(text);

    [Test]
    public void A_car_takes_one_bay_and_a_minibus_takes_two()
    {
        Assert.Multiple(() =>
        {
            Assert.That(new Car(Plate("07ABC123")).SpacesRequired, Is.EqualTo(1));
            Assert.That(new Motorcycle(Plate("07MOT01")).SpacesRequired, Is.EqualTo(1));
            Assert.That(new Minibus(Plate("07BUS42")).SpacesRequired, Is.EqualTo(2));
        });
    }

    [Test]
    public void Counts_space_polymorphically_without_asking_the_vehicle_type()
    {
        var level = new ParkingLevel(capacity: 10);

        level.TryAdmit(new Car(Plate("07ABC123")));
        level.TryAdmit(new Motorcycle(Plate("07MOT01")));
        level.TryAdmit(new Minibus(Plate("07BUS42")));

        // Three vehicles, four bays: the minibus counts twice.
        Assert.That(level.Parked, Has.Count.EqualTo(3));
        Assert.That(level.SpacesUsed, Is.EqualTo(4));
    }

    [Test]
    public void Refuses_a_vehicle_that_does_not_fit()
    {
        var level = new ParkingLevel(capacity: 1);

        var admitted = level.TryAdmit(new Minibus(Plate("07BUS42")));

        Assert.That(admitted, Is.False);
        Assert.That(level.SpacesFree, Is.EqualTo(1));
    }

    [Test]
    public void Rejects_a_capacity_that_is_not_positive()
    {
        Assert.Throws<ArgumentOutOfRangeException>(() => new ParkingLevel(0));
    }
}
