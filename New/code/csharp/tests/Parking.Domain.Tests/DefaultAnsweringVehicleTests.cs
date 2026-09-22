using NUnit.Framework;
using Parking.Antipatterns;

namespace Parking.Domain.Tests;

/// <summary>
/// This test asserts that the counterexample really does have the weakness the
/// Week 1 lecture claims: a default implementation lets a subclass forget to
/// override it and still compile.
/// </summary>
[TestFixture]
public class DefaultAnsweringVehicleTests
{
    [Test]
    public void A_forgotten_override_compiles_and_silently_reports_the_wrong_answer()
    {
        var minibus = new ForgottenMinibus();

        // A real minibus needs two bays. Nobody told this one.
        Assert.That(minibus.SpacesRequired, Is.EqualTo(1));
    }
}
