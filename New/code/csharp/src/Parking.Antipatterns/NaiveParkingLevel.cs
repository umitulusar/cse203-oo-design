namespace Parking.Antipatterns;

/// <summary>
/// COUNTEREXAMPLE — do not copy. The same feature as Parking.Domain.ParkingLevel,
/// written without polymorphism.
/// </summary>
/// <remarks>
/// This class knows the name of every vehicle type in the system. Adding one more
/// means editing this file — and every other file that switches on
/// <see cref="VehicleKind"/>. That is the cost the abstract Vehicle removes.
/// </remarks>
public sealed class NaiveParkingLevel
{
    private readonly List<NaiveVehicle> _parked = [];

    /// <summary>Total bays on this level.</summary>
    public int Capacity { get; }

    /// <summary>Creates a level with the given number of bays.</summary>
    public NaiveParkingLevel(int capacity) => Capacity = capacity;

    /// <summary>Bays currently occupied.</summary>
    public int SpacesUsed
    {
        get
        {
            var used = 0;
            foreach (var vehicle in _parked)
            {
                // Every new vehicle type reopens this switch.
                used += vehicle.Kind switch
                {
                    VehicleKind.Motorcycle => 1,
                    VehicleKind.Car => 1,
                    VehicleKind.Minibus => 2,
                    _ => throw new NotSupportedException($"Unknown kind: {vehicle.Kind}"),
                };
            }

            return used;
        }
    }

    /// <summary>Admits a vehicle without checking anything at all.</summary>
    public void Admit(NaiveVehicle vehicle) => _parked.Add(vehicle);
}
