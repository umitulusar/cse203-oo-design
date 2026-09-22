namespace Parking.Domain;

/// <summary>
/// What happened, sent to anyone who asked to be told.
/// </summary>
/// <remarks>
/// Week 8. An event payload is a value object like any other: immutable, equal by
/// value, validated once. Subscribers receive the same instance, so if it were
/// mutable one subscriber could corrupt what the next one sees.
/// </remarks>
/// <param name="LevelName">Which level changed.</param>
/// <param name="SpacesUsed">Bays occupied after the change.</param>
/// <param name="Capacity">Total bays on the level.</param>
public sealed record OccupancyChanged(string LevelName, int SpacesUsed, int Capacity)
{
    /// <summary>Bays still free after the change.</summary>
    public int SpacesFree => Capacity - SpacesUsed;

    /// <summary>Whether the level has just filled up.</summary>
    public bool IsFull => SpacesFree == 0;
}
