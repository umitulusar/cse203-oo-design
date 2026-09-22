namespace Parking.Domain;

/// <summary>
/// Delivers a receipt to a driver, somehow.
/// </summary>
/// <remarks>
/// Week 6: one member, because exactly one caller needs exactly this. Compare
/// with the nine-member counterexample in Parking.Antipatterns.
/// <para>
/// It is also the second dependency in this course that exists because the real
/// implementation reaches outside the program — printing, emailing, or calling a
/// service. Like IClock, it is here so a test can watch what happened.
/// </para>
/// </remarks>
public interface IReceiptSender
{
    /// <summary>Delivers a receipt for a completed, priced stay.</summary>
    void Send(Ticket ticket, Money amount);
}
