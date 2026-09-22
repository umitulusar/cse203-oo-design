namespace Parking.Domain;

/// <summary>A barrier that can be open or closed. The receiver in the pattern.</summary>
public sealed class Barrier
{
    /// <summary>Whether the barrier is currently raised.</summary>
    public bool IsOpen { get; private set; }

    /// <summary>Raises the barrier.</summary>
    public void Open() => IsOpen = true;

    /// <summary>Lowers the barrier.</summary>
    public void Close() => IsOpen = false;
}

/// <summary>Opens a barrier, and closes it again on undo.</summary>
public sealed class OpenBarrier : IOperatorCommand
{
    private readonly Barrier _barrier;
    private bool _wasOpen;

    /// <summary>Targets a barrier.</summary>
    public OpenBarrier(Barrier barrier)
    {
        ArgumentNullException.ThrowIfNull(barrier);
        _barrier = barrier;
    }

    /// <inheritdoc />
    public string Description => "Open barrier";

    /// <inheritdoc />
    public void Execute()
    {
        // Remember what we are undoing TO, not what we assume it was.
        _wasOpen = _barrier.IsOpen;
        _barrier.Open();
    }

    /// <inheritdoc />
    public void Undo()
    {
        if (_wasOpen)
        {
            _barrier.Open();
        }
        else
        {
            _barrier.Close();
        }
    }
}

/// <summary>Closes a level for maintenance, and reopens it on undo.</summary>
public sealed class CloseLevel : IOperatorCommand
{
    private readonly HashSet<string> _closedLevels;
    private readonly string _level;
    private bool _wasAlreadyClosed;

    /// <summary>Targets a level in the shared set of closures.</summary>
    public CloseLevel(HashSet<string> closedLevels, string level)
    {
        ArgumentNullException.ThrowIfNull(closedLevels);
        ArgumentException.ThrowIfNullOrWhiteSpace(level);
        _closedLevels = closedLevels;
        _level = level;
    }

    /// <inheritdoc />
    public string Description => $"Close level {_level}";

    /// <inheritdoc />
    public void Execute()
    {
        _wasAlreadyClosed = !_closedLevels.Add(_level);
    }

    /// <inheritdoc />
    public void Undo()
    {
        if (!_wasAlreadyClosed)
        {
            _closedLevels.Remove(_level);
        }
    }
}
