namespace Parking.Antipatterns;

/// <summary>
/// COUNTEREXAMPLE — do not copy. The Week 7 Singleton.
/// </summary>
/// <remarks>
/// It solves a real problem — one clock, reachable from anywhere — and creates
/// three worse ones.
/// <list type="number">
/// <item>It is a hidden dependency: a class that calls GlobalClock.Instance says
/// nothing about it in its constructor, so you cannot tell what it needs.</item>
/// <item>It is global mutable state: one test that changes it changes every
/// other test, and the order they run in starts to matter.</item>
/// <item>It cannot be substituted: there is no seam to put a fake in.</item>
/// </list>
/// Compare with IClock, which is the same idea without any of the three.
/// </remarks>
public sealed class GlobalClock
{
    private static GlobalClock? _instance;

    private GlobalClock()
    {
    }

    /// <summary>The one and only instance.</summary>
    public static GlobalClock Instance => _instance ??= new GlobalClock();

    /// <summary>An offset applied to every reading. Anyone can change it.</summary>
    public TimeSpan Offset { get; set; }

    /// <summary>The current moment, according to whoever last set Offset.</summary>
    public DateTimeOffset Now => DateTimeOffset.UnixEpoch + Offset;

    /// <summary>Resets the singleton, which real singletons cannot do.</summary>
    /// <remarks>
    /// This only exists so the Week 7 tests can run in any order. Needing it at
    /// all is the clearest evidence of the problem.
    /// </remarks>
    public static void ResetForTests()
    {
        _instance = null;
    }
}
