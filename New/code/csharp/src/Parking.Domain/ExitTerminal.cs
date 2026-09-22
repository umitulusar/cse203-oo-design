namespace Parking.Domain;

/// <summary>
/// The machine a driver pays at on the way out.
/// </summary>
/// <remarks>
/// Week 6, Dependency Inversion. This is a high-level policy class: it knows the
/// SEQUENCE — close the session, price it, deliver a receipt — and nothing else.
/// <para>
/// Every collaborator arrives through the constructor as an abstraction. It has
/// no idea whether the clock is real, whether the receipt is printed or emailed,
/// or which tariffs exist. That is what "depend on abstractions, not details"
/// buys: this class is finished, and the details can keep changing.
/// </para>
/// </remarks>
public sealed class ExitTerminal
{
    private readonly SessionRegistry _sessions;
    private readonly TariffBook _tariffs;
    private readonly IReceiptSender _receipts;

    /// <summary>Wires the terminal to its collaborators.</summary>
    public ExitTerminal(SessionRegistry sessions, TariffBook tariffs, IReceiptSender receipts)
    {
        ArgumentNullException.ThrowIfNull(sessions);
        ArgumentNullException.ThrowIfNull(tariffs);
        ArgumentNullException.ThrowIfNull(receipts);
        _sessions = sessions;
        _tariffs = tariffs;
        _receipts = receipts;
    }

    /// <summary>Settles a stay and lets the driver out.</summary>
    /// <returns>The amount charged.</returns>
    public Money Settle(string ticketNumber, string tariffName)
    {
        var session = _sessions.Release(ticketNumber);
        var amount = _tariffs.PriceFor(tariffName, session);
        _receipts.Send(session.Ticket, amount);
        return amount;
    }
}
