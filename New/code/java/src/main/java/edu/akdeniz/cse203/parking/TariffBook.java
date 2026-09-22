package edu.akdeniz.cse203.parking;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/**
 * The tariffs this car park currently offers.
 *
 * <p>Week 4: the registry that makes the Open-Closed Principle concrete. Adding
 * a tariff means registering one more object here. No existing class is edited,
 * and nothing in this file mentions any particular tariff by name.
 */
public final class TariffBook {

    private final Map<String, Tariff> tariffs = new HashMap<>();

    /**
     * Creates a book from the tariffs the car park offers today.
     *
     * @param offered the tariffs on offer
     * @throws IllegalArgumentException if two tariffs share a name
     */
    public TariffBook(Collection<Tariff> offered) {
        Objects.requireNonNull(offered, "offered");

        for (var tariff : offered) {
            var key = tariff.name().toLowerCase(Locale.ROOT);
            if (tariffs.putIfAbsent(key, tariff) != null) {
                throw new IllegalArgumentException("Duplicate tariff name: " + tariff.name());
            }
        }
    }

    /**
     * Creates a book from the tariffs the car park offers today.
     *
     * @param offered the tariffs on offer
     * @return the book
     */
    public static TariffBook of(Tariff... offered) {
        return new TariffBook(List.of(offered));
    }

    /** Returns the names on offer, in lower case. */
    public Set<String> names() {
        return Set.copyOf(tariffs.keySet());
    }

    /**
     * Prices a completed session under the named tariff.
     *
     * @param tariffName the tariff to apply
     * @param session    the completed session
     * @return the amount owed
     * @throws NoSuchElementException if there is no tariff by that name
     */
    public Money priceFor(String tariffName, ParkingSession session) {
        Objects.requireNonNull(tariffName, "tariffName");
        Objects.requireNonNull(session, "session");

        var tariff = tariffs.get(tariffName.toLowerCase(Locale.ROOT));
        if (tariff == null) {
            throw new NoSuchElementException("No tariff named " + tariffName);
        }

        return tariff.priceFor(session.stay());
    }
}
