namespace Parking.Domain;

/// <summary>
/// One stay: a vehicle enters, occupies space, and eventually leaves.
/// </summary>
/// <remarks>
/// The verbs in the Week 2 use case - enter, leave - became the two methods that
/// change this object. Everything else about it is derived, not stored.
/// </remarks>
public sealed class ParkingSession
{
    /// <summary>The ticket issued when the vehicle entered.</summary>
    public Ticket Ticket { get; }

    /// <summary>The vehicle occupying the space.</summary>
    public Vehicle Vehicle { get; }

    /// <summary>When the vehicle entered.</summary>
    public DateTimeOffset EntryTime => Ticket.IssuedAt;

    /// <summary>When the vehicle left, or <c>null</c> while it is still parked.</summary>
    public DateTimeOffset? ExitTime { get; private set; }

    /// <summary>Whether the vehicle is still parked.</summary>
    public bool IsOpen => ExitTime is null;

    /// <summary>Opens a session for a vehicle that has just entered.</summary>
    public ParkingSession(Ticket ticket, Vehicle vehicle)
    {
        ArgumentNullException.ThrowIfNull(ticket);
        ArgumentNullException.ThrowIfNull(vehicle);

        if (ticket.Plate != vehicle.Plate)
        {
            throw new ArgumentException(
                $"Ticket {ticket.Number} was issued to {ticket.Plate}, not {vehicle.Plate}.",
                nameof(ticket));
        }

        Ticket = ticket;
        Vehicle = vehicle;
    }

    /// <summary>Closes the session as the vehicle leaves.</summary>
    /// <returns>How long the vehicle stayed.</returns>
    /// <exception cref="InvalidOperationException">The session is already closed.</exception>
    /// <exception cref="ArgumentOutOfRangeException">Exit is before entry.</exception>
    public TimeSpan Close(DateTimeOffset exitTime)
    {
        if (!IsOpen)
        {
            throw new InvalidOperationException(
                $"Session for {Ticket.Number} was already closed at {ExitTime}.");
        }

        if (exitTime < EntryTime)
        {
            throw new ArgumentOutOfRangeException(
                nameof(exitTime), "A vehicle cannot leave before it arrived.");
        }

        ExitTime = exitTime;
        return Stay;
    }

    /// <summary>The completed stay. Zero while the session is still open.</summary>
    public TimeSpan Stay => ExitTime is { } exit ? exit - EntryTime : TimeSpan.Zero;

    /// <summary>How long the vehicle has been parked as at the given moment.</summary>
    /// <remarks>
    /// A closed session ignores <paramref name="now"/>: its stay is already fixed.
    /// </remarks>
    public TimeSpan StayAsAt(DateTimeOffset now) => (ExitTime ?? now) - EntryTime;
}
