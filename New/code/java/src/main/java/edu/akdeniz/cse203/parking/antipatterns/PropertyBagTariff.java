package edu.akdeniz.cse203.parking.antipatterns;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

/**
 * COUNTEREXAMPLE - do not copy. A tariff described by an untyped property bag.
 *
 * <p>This is the design the 2006-era textbook arrives at, and the previous
 * version of this course presented it as the goal. It is genuinely flexible:
 * a new field needs no recompile. It also throws away every guarantee the
 * compiler was giving you - a mistyped key, a value of the wrong type, and a
 * missing entry are all legal, and all found at runtime by a customer.
 *
 * <p>One detail worth knowing if you come from C#: Java generics are erased,
 * so the unchecked cast inside {@link #get} does not itself throw on a type
 * mismatch. The {@code ClassCastException} instead fires at the call site
 * that first uses the value as its real type - here, inside {@link #price},
 * where the result is assigned to a {@code BigDecimal} local. The mistake is
 * still caught; it just surfaces one line later than a C# reader might expect.
 */
public final class PropertyBagTariff {

    private final Map<String, Object> spec = new HashMap<>();

    /**
     * Sets a property. Any name, any value, no checking.
     *
     * @param key   any name at all
     * @param value any value at all
     */
    public void set(String key, Object value) {
        spec.put(key, value);
    }

    /**
     * Reads a property, casting blindly.
     *
     * @param key  the property name
     * @param <T>  the type the caller assumes it is
     * @return the value, cast to whatever the caller asked for
     * @throws NoSuchElementException nobody set that key
     */
    @SuppressWarnings("unchecked")
    public <T> T get(String key) {
        if (!spec.containsKey(key)) {
            throw new NoSuchElementException("No property named " + key);
        }
        return (T) spec.get(key);
    }

    /**
     * Prices a stay from whatever happens to be in the bag.
     *
     * @param stay how long the vehicle was parked
     * @return the amount owed, if the bag happens to hold the right things
     */
    public BigDecimal price(Duration stay) {
        var hours = BigDecimal.valueOf((stay.toMinutes() + 59) / 60);
        BigDecimal perHour = get("perHour");
        return hours.multiply(perHour);
    }
}
