package edu.akdeniz.cse203.parking;

import java.util.Objects;
import java.util.Optional;

/**
 * An area of the car park with an admission rule, built by composition.
 *
 * <p>Week 5: the replacement for a Liskov-violating subclass. This class HAS a
 * level and HAS a policy; it is not a special kind of level. Nothing that holds
 * a ParkingLevel can be handed one of these by mistake, so nothing can be
 * surprised by it.
 */
public final class RestrictedArea {

    private final ParkingLevel level;
    private final AdmissionPolicy policy;

    /**
     * Wraps a level with an admission rule.
     *
     * @param level  the bays
     * @param policy who may use them
     */
    public RestrictedArea(ParkingLevel level, AdmissionPolicy policy) {
        this.level = Objects.requireNonNull(level, "level");
        this.policy = Objects.requireNonNull(policy, "policy");
    }

    /** Returns what the signage says. */
    public String description() {
        return policy.description();
    }

    /** Returns the bays still available, regardless of who may use them. */
    public int spacesFree() {
        return level.spacesFree();
    }

    /**
     * Returns why a vehicle was turned away, or empty if it may be admitted.
     *
     * @param vehicle the arriving vehicle
     * @return the reason for refusal, if any
     */
    public Optional<String> refuse(Vehicle vehicle) {
        Objects.requireNonNull(vehicle, "vehicle");

        if (!policy.allows(vehicle)) {
            return Optional.of(description() + ": " + vehicle.plate() + " is not permitted here.");
        }
        if (vehicle.spacesRequired() > level.spacesFree()) {
            return Optional.of("No room: " + vehicle.plate()
                    + " needs " + vehicle.spacesRequired() + " bays.");
        }
        return Optional.empty();
    }

    /**
     * Admits a vehicle if the policy allows it and it fits.
     *
     * @param vehicle the arriving vehicle
     * @return {@code true} if admitted
     */
    public boolean tryAdmit(Vehicle vehicle) {
        return refuse(vehicle).isEmpty() && level.tryAdmit(vehicle);
    }
}
