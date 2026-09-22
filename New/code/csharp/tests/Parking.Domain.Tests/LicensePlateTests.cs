using NUnit.Framework;
using Parking.Domain;

namespace Parking.Domain.Tests;

[TestFixture]
public class LicensePlateTests
{
    [Test]
    public void Normalises_case_and_surrounding_whitespace()
    {
        var plate = new LicensePlate("  07 abc 123 ");

        Assert.That(plate.Value, Is.EqualTo("07 ABC 123"));
    }

    [TestCase("")]
    [TestCase("   ")]
    public void Rejects_a_blank_plate(string candidate)
    {
        Assert.Throws<ArgumentException>(() => new LicensePlate(candidate));
    }

    [Test]
    public void Two_plates_with_the_same_text_are_equal()
    {
        // Records give us value equality for free - no Equals override to write.
        Assert.That(new LicensePlate("07ABC123"), Is.EqualTo(new LicensePlate("07abc123")));
    }
}
