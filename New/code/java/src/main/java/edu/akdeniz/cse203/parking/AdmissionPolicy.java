package edu.akdeniz.cse203.parking;

/**
 * Decides whether a vehicle is allowed into an area, ignoring whether it fits.
 *
 * <p>Week 5: the rule that a Liskov-violating subclass was trying to smuggle
 * into an override. Making it a separate object means "does it fit?" and "is it
 * allowed?" stay separate questions - and it is Strategy again, one week on.
 */
public interface AdmissionPolicy {

    /**
     * Returns a description for signage and error messages.
     *
     * @return the rule, in words
     */
    String description();

    /**
     * Returns whether this vehicle is permitted, ignoring available space.
     *
     * @param vehicle the arriving vehicle
     * @return {@code true} if permitted
     */
    boolean allows(Vehicle vehicle);

    /**
     * Returns a policy that lets everything in.
     *
     * @return the default policy for an ordinary level
     */
    static AdmissionPolicy openToAll() {
        return new AdmissionPolicy() {
            @Override
            public String description() {
                return "Open to all vehicles";
            }

            @Override
            public boolean allows(Vehicle vehicle) {
                return true;
            }
        };
    }

    /**
     * Returns a policy that lets in only vehicles of one concrete type.
     *
     * @param permitted the permitted vehicle class
     * @return the policy
     */
    static AdmissionPolicy onlyType(Class<? extends Vehicle> permitted) {
        return new AdmissionPolicy() {
            @Override
            public String description() {
                return permitted.getSimpleName() + " only";
            }

            @Override
            public boolean allows(Vehicle vehicle) {
                return permitted.isInstance(vehicle);
            }
        };
    }
}
