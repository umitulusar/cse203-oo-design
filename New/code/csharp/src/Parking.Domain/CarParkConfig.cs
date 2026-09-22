namespace Parking.Domain;

/// <summary>
/// How this car park is set up.
/// </summary>
/// <remarks>
/// Week 7: the case against writing a Builder. Five optional settings is exactly
/// the situation the Builder pattern was invented for — and in C# 14 the
/// <c>with</c> expression on a record does the same job with no extra class,
/// no <c>Build()</c> call, and no risk of forgetting a field.
/// <para>
/// Builder still earns its place when construction is genuinely multi-step, when
/// the object must be validated as a whole before it exists, or in Java, which
/// has no <c>with</c>.
/// </para>
/// </remarks>
public sealed record CarParkConfig
{
    /// <summary>Number of parking levels.</summary>
    public int Levels { get; init; } = 3;

    /// <summary>Bays on each level.</summary>
    public int BaysPerLevel { get; init; } = 100;

    /// <summary>Charge per started hour.</summary>
    public decimal HourlyRate { get; init; } = 20m;

    /// <summary>Most that may be charged per day.</summary>
    public decimal DailyCap { get; init; } = 120m;

    /// <summary>Whether staff park free.</summary>
    public bool StaffExempt { get; init; } = true;

    /// <summary>The standard campus setup.</summary>
    public static CarParkConfig Standard { get; } = new();

    /// <summary>Total bays across all levels.</summary>
    public int TotalBays => Levels * BaysPerLevel;
}
