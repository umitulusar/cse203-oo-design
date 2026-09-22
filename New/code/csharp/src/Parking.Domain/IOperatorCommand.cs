namespace Parking.Domain;

/// <summary>
/// Something a parking officer can do, packaged as an object.
/// </summary>
/// <remarks>
/// Week 10, Command. In Week 4 a Strategy could collapse into a lambda because it
/// was one method. This cannot: a command needs to know how to undo itself, and
/// a lambda has one body, not two.
/// <para>
/// That is the honest rule for telling the two apart. Strategy answers "how do I
/// do this?"; Command answers "here is a thing to do, and here is how to take it
/// back".
/// </para>
/// </remarks>
public interface IOperatorCommand
{
    /// <summary>What appears in the audit log and on the undo button.</summary>
    string Description { get; }

    /// <summary>Performs the action.</summary>
    void Execute();

    /// <summary>Reverses the action.</summary>
    void Undo();
}
