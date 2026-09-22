using NUnit.Framework;
using Parking.Antipatterns;
using Parking.Domain;

namespace Parking.Domain.Tests;

[TestFixture]
public class TariffTests
{
    private static readonly Money PerHour = Money.Lira(20m);

    [TestCase(0.5, 20)]
    [TestCase(1.0, 20)]
    [TestCase(1.1, 40)]
    [TestCase(3.0, 60)]
    public void Hourly_charges_every_started_hour(double hours, decimal expected)
    {
        var tariff = new HourlyTariff(PerHour);

        var price = tariff.PriceFor(TimeSpan.FromHours(hours));

        Assert.That(price, Is.EqualTo(Money.Lira(expected)));
    }

    [Test]
    public void Daily_cap_never_exceeds_the_ceiling()
    {
        var tariff = new DailyCapTariff(new HourlyTariff(PerHour), Money.Lira(120m));

        // Ten started hours would be 200 TL uncapped.
        Assert.That(tariff.PriceFor(TimeSpan.FromHours(10)), Is.EqualTo(Money.Lira(120m)));
    }

    [Test]
    public void Daily_cap_leaves_a_short_stay_alone()
    {
        var tariff = new DailyCapTariff(new HourlyTariff(PerHour), Money.Lira(120m));

        Assert.That(tariff.PriceFor(TimeSpan.FromHours(2)), Is.EqualTo(Money.Lira(40m)));
    }

    [Test]
    public void A_lambda_is_a_strategy_too()
    {
        // No class needed: the rule is one expression.
        ITariff flatFive = new DelegateTariff("OpenDay", _ => Money.Lira(5m));

        Assert.That(flatFive.PriceFor(TimeSpan.FromHours(9)), Is.EqualTo(Money.Lira(5m)));
    }

    [Test]
    public void Staff_park_free()
    {
        Assert.That(new FreeTariff("Staff").PriceFor(TimeSpan.FromDays(2)), Is.EqualTo(Money.Zero));
    }

    [Test]
    public void A_new_tariff_needs_no_change_to_any_existing_class()
    {
        // Registering one more object is the whole change. TariffBook was not edited.
        var book = new TariffBook([
            new HourlyTariff(PerHour),
            new FreeTariff("Staff"),
            new DelegateTariff("NightRate", stay => Money.Lira(8m).Times((decimal)Math.Ceiling(stay.TotalHours))),
        ]);

        var session = ClosedSessionOf(TimeSpan.FromHours(3));

        Assert.That(book.Names, Has.Count.EqualTo(3));
        Assert.That(book.PriceFor("NightRate", session), Is.EqualTo(Money.Lira(24m)));
    }

    [Test]
    public void The_tariff_book_rejects_two_tariffs_with_one_name()
    {
        Assert.Throws<ArgumentException>(() =>
            new TariffBook([new FreeTariff("Staff"), new FreeTariff("staff")]));
    }

    [Test]
    public void Counterexample_throws_on_a_tariff_nobody_added_a_case_for()
    {
        // The designed version has no switch, so it has no case to forget.
        Assert.Throws<NotSupportedException>(
            () => NaiveTariffCalculator.Price((TariffKind)99, TimeSpan.FromHours(1)));
    }

    [Test]
    public void Counterexample_agrees_with_the_designed_version_until_it_must_change()
    {
        var naive = NaiveTariffCalculator.Price(TariffKind.Hourly, TimeSpan.FromHours(3));
        var designed = new HourlyTariff(PerHour).PriceFor(TimeSpan.FromHours(3));

        // Same answer today. The difference is what happens when a tariff is added.
        Assert.That(naive, Is.EqualTo(designed.Amount));
    }

    private static ParkingSession ClosedSessionOf(TimeSpan stay)
    {
        var entry = new DateTimeOffset(2026, 3, 2, 9, 0, 0, TimeSpan.FromHours(3));
        var session = new ParkingSession(
            new Ticket("T0001", new LicensePlate("07ABC123"), entry),
            new Car(new LicensePlate("07ABC123")));
        session.Close(entry + stay);
        return session;
    }
}
