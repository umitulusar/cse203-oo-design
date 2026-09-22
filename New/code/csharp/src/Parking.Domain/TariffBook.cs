namespace Parking.Domain;

/// <summary>
/// The tariffs this car park currently offers.
/// </summary>
/// <remarks>
/// Week 4: the registry that makes the Open-Closed Principle concrete. Adding a
/// tariff means registering one more object here. No existing class is edited,
/// and nothing in this file mentions any particular tariff by name.
/// </remarks>
public sealed class TariffBook
{
    private readonly Dictionary<string, ITariff> _tariffs;

    /// <summary>Creates a book from the tariffs the car park offers today.</summary>
    /// <exception cref="ArgumentException">Two tariffs share a name.</exception>
    public TariffBook(IEnumerable<ITariff> tariffs)
    {
        ArgumentNullException.ThrowIfNull(tariffs);
        _tariffs = new Dictionary<string, ITariff>(StringComparer.OrdinalIgnoreCase);

        foreach (var tariff in tariffs)
        {
            if (!_tariffs.TryAdd(tariff.Name, tariff))
            {
                throw new ArgumentException($"Duplicate tariff name: {tariff.Name}", nameof(tariffs));
            }
        }
    }

    /// <summary>The names on offer.</summary>
    public IReadOnlyCollection<string> Names => _tariffs.Keys;

    /// <summary>Prices a completed session under the named tariff.</summary>
    /// <exception cref="KeyNotFoundException">No tariff by that name.</exception>
    public Money PriceFor(string tariffName, ParkingSession session)
    {
        ArgumentNullException.ThrowIfNull(session);

        if (!_tariffs.TryGetValue(tariffName, out var tariff))
        {
            throw new KeyNotFoundException($"No tariff named {tariffName}.");
        }

        return tariff.PriceFor(session.Stay);
    }
}
