namespace Parking.Antipatterns;

/// <summary>A display that only exists so ChattyLevel can hard-code a call to it.</summary>
public sealed class ConcreteDisplay
{
    /// <summary>The last thing shown, so a test can see it.</summary>
    public string? LastShown { get; private set; }

    /// <summary>Shows a message on the sign.</summary>
    public void Show(string message) => LastShown = message;
}

/// <summary>A logger that only exists so ChattyLevel can hard-code a call to it.</summary>
public sealed class ConcreteLogger
{
    private readonly List<string> _lines = [];

    /// <summary>Everything written so far.</summary>
    public IReadOnlyList<string> Lines => _lines;

    /// <summary>Writes a line.</summary>
    public void Write(string line) => _lines.Add(line);
}

/// <summary>
/// COUNTEREXAMPLE — do not copy. The Week 8 "before" picture: a level that
/// notifies its observers by calling them directly.
/// </summary>
/// <remarks>
/// It works. It is also the reason nobody can add a fourth thing that cares about
/// occupancy without editing this class — and the reason a test of parking
/// arithmetic has to construct a display and a logger it does not care about.
/// <para>
/// Notice the shape: this is the Open-Closed Principle being violated again, but
/// along a different axis. In Week 4 it was a switch over tariffs; here it is a
/// list of hard-coded collaborators.
/// </para>
/// </remarks>
public sealed class ChattyLevel
{
    private readonly ConcreteDisplay _display;
    private readonly ConcreteLogger _logger;
    private readonly int _capacity;
    private int _used;

    /// <summary>Creates a level that knows exactly who to tell.</summary>
    public ChattyLevel(int capacity, ConcreteDisplay display, ConcreteLogger logger)
    {
        _capacity = capacity;
        _display = display;
        _logger = logger;
    }

    /// <summary>Bays still free.</summary>
    public int SpacesFree => _capacity - _used;

    /// <summary>Admits a vehicle, then tells everyone it was told to tell.</summary>
    public bool TryAdmit(int spacesRequired)
    {
        if (spacesRequired > SpacesFree)
        {
            return false;
        }

        _used += spacesRequired;

        // Every new observer means editing this method.
        _display.Show($"Spaces free: {SpacesFree}");
        _logger.Write($"admitted; free={SpacesFree}");

        return true;
    }
}
