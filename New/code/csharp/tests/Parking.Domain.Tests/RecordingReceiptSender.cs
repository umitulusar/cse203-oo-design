using Parking.Domain;

namespace Parking.Domain.Tests;

/// <summary>
/// A receipt sender that posts nothing and remembers everything.
/// </summary>
/// <remarks>
/// Week 6: the second test double in the course, and the reason IReceiptSender
/// exists. Real delivery reaches outside the program; a test needs to see what
/// WOULD have been sent.
/// </remarks>
internal sealed class RecordingReceiptSender : IReceiptSender
{
    private readonly List<(Ticket Ticket, Money Amount)> _sent = [];

    public IReadOnlyList<(Ticket Ticket, Money Amount)> Sent => _sent;

    public void Send(Ticket ticket, Money amount) => _sent.Add((ticket, amount));
}
