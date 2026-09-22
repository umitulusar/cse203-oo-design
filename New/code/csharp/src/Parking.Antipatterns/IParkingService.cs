namespace Parking.Antipatterns;

/// <summary>
/// COUNTEREXAMPLE — do not copy. The Week 6 fat interface.
/// </summary>
/// <remarks>
/// Nine members, and no caller wants more than three of them. The entry barrier
/// needs Admit. The exit terminal needs Price and Release. The occupancy display
/// needs SpacesFree. Yet each of them is handed all nine, and every test double
/// has to stub all nine to exercise one.
/// <para>
/// Interface Segregation Principle: no client should be forced to depend on
/// members it does not use.
/// </para>
/// </remarks>
public interface IParkingService
{
    /// <summary>Admits a vehicle at the barrier.</summary>
    string Admit(string plate);

    /// <summary>Releases a vehicle at the exit.</summary>
    void Release(string ticket);

    /// <summary>Prices a completed stay.</summary>
    decimal Price(string ticket);

    /// <summary>Bays still free.</summary>
    int SpacesFree();

    /// <summary>Emails a receipt.</summary>
    void EmailReceipt(string ticket, string address);

    /// <summary>Prints a receipt on the terminal.</summary>
    void PrintReceipt(string ticket);

    /// <summary>Writes the day's takings to the accounting export.</summary>
    void ExportTakings(DateOnly day);

    /// <summary>Adds a tariff to the price list.</summary>
    void AddTariff(string name, decimal perHour);

    /// <summary>Opens or closes a level for maintenance.</summary>
    void SetLevelOpen(int level, bool open);
}
