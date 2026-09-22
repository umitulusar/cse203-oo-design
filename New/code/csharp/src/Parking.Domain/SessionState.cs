namespace Parking.Domain;

/// <summary>
/// One stage of a parking session's life.
/// </summary>
/// <remarks>
/// Week 9, the State pattern. Each state answers the same three questions, and
/// each answers them differently. A state that cannot do something does not test
/// a flag — it simply does not offer that transition, and says so.
/// <para>
/// The gain over booleans: illegal states are not representable. There is no
/// combination of fields that means "left without paying", because there are no
/// fields — there is one object, and it is always exactly one of three things.
/// </para>
/// </remarks>
public interface ISessionState
{
    /// <summary>The name shown on the terminal and in logs.</summary>
    string Name { get; }

    /// <summary>Takes payment and returns the state that follows.</summary>
    /// <exception cref="InvalidOperationException">Payment is not possible now.</exception>
    ISessionState Pay(Money amount);

    /// <summary>Opens the barrier and returns the state that follows.</summary>
    /// <exception cref="InvalidOperationException">Exit is not possible now.</exception>
    ISessionState Exit();
}

/// <summary>The vehicle is parked and nothing has been paid.</summary>
public sealed class Parked : ISessionState
{
    /// <inheritdoc />
    public string Name => "Parked";

    /// <inheritdoc />
    public ISessionState Pay(Money amount)
    {
        ArgumentNullException.ThrowIfNull(amount);
        return new Paid(amount);
    }

    /// <inheritdoc />
    public ISessionState Exit() =>
        throw new InvalidOperationException("Cannot exit from Parked: the stay has not been paid.");
}

/// <summary>Payment has been taken; the barrier has not opened yet.</summary>
public sealed class Paid : ISessionState
{
    /// <summary>Records what was paid.</summary>
    public Paid(Money amount)
    {
        ArgumentNullException.ThrowIfNull(amount);
        Amount = amount;
    }

    /// <summary>What the driver paid.</summary>
    public Money Amount { get; }

    /// <inheritdoc />
    public string Name => "Paid";

    /// <inheritdoc />
    public ISessionState Pay(Money amount) =>
        throw new InvalidOperationException("Cannot pay twice.");

    /// <inheritdoc />
    public ISessionState Exit() => new Exited(Amount);
}

/// <summary>The vehicle has left. Nothing further can happen.</summary>
public sealed class Exited : ISessionState
{
    /// <summary>Records the completed session.</summary>
    public Exited(Money amountPaid)
    {
        ArgumentNullException.ThrowIfNull(amountPaid);
        AmountPaid = amountPaid;
    }

    /// <summary>What was paid before leaving.</summary>
    public Money AmountPaid { get; }

    /// <inheritdoc />
    public string Name => "Exited";

    /// <inheritdoc />
    public ISessionState Pay(Money amount) =>
        throw new InvalidOperationException("Cannot pay: the vehicle has already left.");

    /// <inheritdoc />
    public ISessionState Exit() =>
        throw new InvalidOperationException("Cannot exit twice.");
}
