namespace Parking.Domain;

/// <summary>
/// Keeps track of who is currently parked.
/// </summary>
/// <remarks>
/// Week 3, Single Responsibility Principle. ParkingLevel answers "is there room?".
/// This class answers "who is here, and since when?". Those are two different
/// reasons to change - the first changes if bays are remodelled, the second if
/// ticketing changes - so they are two classes.
/// </remarks>
public sealed class SessionRegistry
{
    private readonly Dictionary<string, ParkingSession> _open = [];
    private readonly IClock _clock;
    private int _nextTicket = 1;

    /// <summary>Creates a registry that reads the time from the given clock.</summary>
    public SessionRegistry(IClock clock)
    {
        ArgumentNullException.ThrowIfNull(clock);
        _clock = clock;
    }

    /// <summary>How many vehicles are currently parked.</summary>
    public int OpenCount => _open.Count;

    /// <summary>Issues a ticket and opens a session for an arriving vehicle.</summary>
    public ParkingSession Admit(Vehicle vehicle)
    {
        ArgumentNullException.ThrowIfNull(vehicle);

        var ticket = new Ticket($"T{_nextTicket++:0000}", vehicle.Plate, _clock.Now);
        var session = new ParkingSession(ticket, vehicle);
        _open.Add(ticket.Number, session);
        return session;
    }

    /// <summary>Closes the session for a ticket as the vehicle leaves.</summary>
    /// <exception cref="KeyNotFoundException">No open session for that ticket.</exception>
    public ParkingSession Release(string ticketNumber)
    {
        if (!_open.Remove(ticketNumber, out var session))
        {
            throw new KeyNotFoundException($"No open session for ticket {ticketNumber}.");
        }

        session.Close(_clock.Now);
        return session;
    }
}
