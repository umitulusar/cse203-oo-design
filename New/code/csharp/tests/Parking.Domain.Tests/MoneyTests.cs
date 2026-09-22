using NUnit.Framework;
using Parking.Domain;

namespace Parking.Domain.Tests;

[TestFixture]
public class MoneyTests
{
    [Test]
    public void Operations_return_a_new_amount_and_leave_the_original_alone()
    {
        var original = Money.Lira(20m);

        var sum = original.Plus(Money.Lira(5m));

        Assert.That(sum.Amount, Is.EqualTo(25m));
        Assert.That(original.Amount, Is.EqualTo(20m), "immutability: the original must not change");
    }

    [Test]
    public void Two_amounts_with_the_same_value_are_equal()
    {
        Assert.That(Money.Lira(12.50m), Is.EqualTo(Money.Lira(12.50m)));
    }

    [Test]
    public void Rejects_a_negative_amount()
    {
        Assert.Throws<ArgumentOutOfRangeException>(() => Money.Lira(-1m));
    }

    [Test]
    public void Rounds_to_two_decimal_places_away_from_zero()
    {
        Assert.That(Money.Lira(1.005m).Amount, Is.EqualTo(1.01m));
    }

    [Test]
    public void Min_picks_the_smaller_amount()
    {
        Assert.That(Money.Min(Money.Lira(30m), Money.Lira(12m)), Is.EqualTo(Money.Lira(12m)));
    }
}
