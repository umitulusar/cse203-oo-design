namespace Parking.Domain;

/// <summary>
/// The ticket a driver takes at the barrier.
/// </summary>
/// <remarks>
/// A noun straight out of the Week 2 use case: "the barrier issues a ticket".
/// It is a record because it is a fact about a moment, not a thing that changes -
/// a ticket that has been issued never becomes a different ticket.
/// </remarks>
/// <param name="Number">The ticket number printed at the barrier.</param>
/// <param name="Plate">The plate read on entry.</param>
/// <param name="IssuedAt">When the barrier issued it.</param>
public sealed record Ticket(string Number, LicensePlate Plate, DateTimeOffset IssuedAt)
{
    /// <inheritdoc />
    public override string ToString() => $"Ticket {Number} ({Plate})";
}
