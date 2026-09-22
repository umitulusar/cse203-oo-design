namespace Parking.Domain;

/// <summary>
/// The officer's console: runs commands and can take them back.
/// </summary>
/// <remarks>
/// Week 10. This is the Invoker, and like the TariffBook in Week 4 it names no
/// concrete command. It holds a history, which is the thing you get for free once
/// an action is an object: you can keep it, log it, replay it, or reverse it.
/// <para>
/// Try to build this with lambdas and you will find you can store the doing but
/// not the undoing.
/// </para>
/// </remarks>
public sealed class OperatorConsole
{
    private readonly List<IOperatorCommand> _history = [];

    /// <summary>What has been done, oldest first.</summary>
    public IReadOnlyList<string> History =>
        _history.Select(command => command.Description).ToList();

    /// <summary>Whether there is anything to undo.</summary>
    public bool CanUndo => _history.Count > 0;

    /// <summary>Runs a command and records it.</summary>
    public void Run(IOperatorCommand command)
    {
        ArgumentNullException.ThrowIfNull(command);
        command.Execute();
        _history.Add(command);
    }

    /// <summary>Reverses the most recent command.</summary>
    /// <exception cref="InvalidOperationException">Nothing has been done yet.</exception>
    public void Undo()
    {
        if (_history.Count == 0)
        {
            throw new InvalidOperationException("Nothing to undo.");
        }

        var last = _history[^1];
        _history.RemoveAt(_history.Count - 1);
        last.Undo();
    }
}
